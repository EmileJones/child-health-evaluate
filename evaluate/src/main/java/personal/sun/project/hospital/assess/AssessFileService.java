package personal.sun.project.hospital.assess;


import org.apache.poi.ss.usermodel.*;
import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.assess.rule.*;
import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.exception.CanNotBeResolvedException;
import personal.sun.project.hospital.service.IAssessFileService;
import personal.sun.project.hospital.service.IAssessService;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.thread.ThreadPool;
import personal.sun.project.hospital.utils.HosipitalUtil;
import personal.sun.utils.ExcelUtil;
import personal.sun.utils.NumberUtil;
import personal.sun.utils.SecurityUtil;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class AssessFileService implements IAssessFileService {
    private static final Logger logger = LoggerFactory.getLogger(AssessFileService.class);

    @Autowired
    private IAssessService assessService;
    @Autowired
    private IChildrenDBService childrenDBService;
    @Value("${hospital.record-path}")
    private final String RECORD_ROOT_DIR = "records";

    @Override
    public InputStream assessFile(InputStream excelInputStream, Long userId) {
        Workbook workbook;
        try {
            workbook = WorkbookFactory.create(excelInputStream);
        } catch (IOException e) {
            throw new CanNotBeResolvedException("无法解析的文件", e);
        }
        // 将上传的文件记录
        ByteArrayInputStream workbookInputStream = ExcelUtil.workbookToByteArrayInputstream(workbook);
        ThreadPool.submit(() -> saveFile(workbookInputStream));

        ExcelReader excelReader = new ExcelReader(workbook);
        excelReader.register(new TitleRule());
        excelReader.register(new DateRule());
        excelReader.register(new IdentityRule());
        excelReader.register(new InspectDataRule());
        excelReader.register(new PhoneRule());
        excelReader.register(new AgeRule());
        // 得到学生数据
        List<ChildInformation> childrenInfo = excelReader.getAllChildrenInfo();
        // 评估
        childrenInfo = assessService.assessChildren(childrenInfo, userId);
        // 存入数据库
        childrenDBService.insertChildren(childrenInfo, userId);
        // 写入结果
        writeResultToExcel(workbook, childrenInfo);
        return ExcelUtil.workbookToByteArrayInputstream(workbook);
    }


    private void writeResultToExcel(Workbook workbook, List<ChildInformation> data) {
        Map<String, ChildInformation> identityMapChildInformation = data.stream()
                .collect(Collectors.toMap(ChildInformation::getIdentity, datum -> datum));
        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            writeResultToSheet(workbook.getSheetAt(i), identityMapChildInformation);
        }
    }

    private void writeResultToSheet(Sheet sheet, Map<String, ChildInformation> identityMapChildInformation) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            if (ExcelUtil.isEmptyRow(upRow))
                continue;
            String identity = upRow.getCell(6).getStringCellValue();
            ChildInformation childInformation = identityMapChildInformation.get(identity);
            if (Objects.isNull(childInformation))
                continue;
            InspectInformation inspectInformation = childInformation.getInspectInfos().get(0);
            AssessResult assessResult = inspectInformation.getAssessResult();
            if (Objects.isNull(assessResult))
                continue;
            upRow.createCell(2).setCellValue(HosipitalUtil.ageToString(inspectInformation.getAgeMonth()));
            upRow.createCell(20).setCellValue(assessResult.getAgeHeight());
            upRow.createCell(21).setCellValue(assessResult.getAgeWeight());
            upRow.createCell(22).setCellValue(assessResult.getHeightWeight());
            upRow.createCell(23).setCellValue(assessResult.getHb());
            upRow.createCell(29).setCellValue(Objects.nonNull(assessResult.getEyesight()) ? String.join(",", assessResult.getEyesight()) : null);
            upRow.createCell(30).setCellValue(Objects.nonNull(assessResult.getRefraction()) ? String.join(",", assessResult.getRefraction()) : null);
        }
    }

    private void saveFile(InputStream workbook) {
        DateTime nowDateTime = new DateTime();
        String dirPath = "/" + nowDateTime.toString("yyyyMMdd");
        byte[] fileBytes;
        try {
            fileBytes = workbook.readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        byte[] md5Bytes = SecurityUtil.md5(fileBytes);
        String s = NumberUtil.toHexString(md5Bytes);
        String fileName = "/" + nowDateTime.toString("hhmmss") + "-" + s + ".xlsx";
        Path filePath = Path.of(RECORD_ROOT_DIR, dirPath, fileName);
        try {
            Files.createDirectories(filePath.getParent());
            Files.write(filePath, fileBytes);
        } catch (IOException e) {
            logger.warn("保存用户文件时发生错误", e);
        }
    }
}
