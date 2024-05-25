package personal.sun.project.hospital.assess;

import org.apache.poi.ss.usermodel.*;
import org.joda.time.DateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.assess.input.ExcelReader;
import personal.sun.project.hospital.assess.input.rule.*;
import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.entity.inspect.UploadStatus;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.project.hospital.exception.CanNotBeResolvedException;
import personal.sun.project.hospital.service.IAssessFileService;
import personal.sun.project.hospital.service.IAssessService;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.thread.ThreadPool;
import personal.sun.project.hospital.utils.HosipitalUtil;
import personal.sun.utils.ExcelUtil;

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
    private String RECORD_ROOT_DIR;

    @Override
    public Workbook assessFile(InputStream excelInputStream, Long userId) {
        Workbook workbook;
        try {
            workbook = WorkbookFactory.create(excelInputStream);
        } catch (IOException e) {
            throw new CanNotBeResolvedException("无法解析的文件", e);
        }
        // 将上传的文件记录
        ThreadPool.submit(() -> saveFile(workbook));
        // 得到学生数据
        ExcelReader excelReader = new ExcelReader(workbook);
        excelReader.register(new TitleRule());
        excelReader.register(new DateRule());
        excelReader.register(new IdentityRule());
        excelReader.register(new InspectDataRule());
        excelReader.register(new PhoneRule());
        excelReader.register(new AgeRule());
        excelReader.register(new HeightRule());
        excelReader.register(new WeightRule());
        excelReader.register(new ToothRule());
        excelReader.register(new HbRule());
        List<ChildInformation> childrenInfo = excelReader.getAllChildrenInfo();
        // 评估
        childrenInfo = assessService.assessChildren(childrenInfo, userId);
        // 存入数据库
        insertChildren(childrenInfo, userId);
        // 写入结果
        writeResultToExcel(workbook, childrenInfo);
        return workbook;
    }

    private void insertChildren(List<ChildInformation> childrenInfos, Long userId) {
        for (var c : childrenInfos) {
            List<InspectInformation> inspectInfos = c.getInspectInfos();
            for (var i : inspectInfos) {
                // 未参加
                UploadStatus attr = new UploadStatus();
                if (i.getOther() != null && i.getOther().contains("未参加体检")) {
                    attr.setNeedUpload(false);
                    attr.setStatus(UploadStatus.DO_NOT_ATTEND_INSPECT);
                    attr.setMessage(null);
                } else if (i.getInspectType() != InspectType.IN_RANGE) {
                    attr.setNeedUpload(false);
                    attr.setStatus(UploadStatus.INIT);
                    attr.setMessage(null);
                } else {
                    attr.setNeedUpload(true);
                    attr.setStatus(UploadStatus.INIT);
                    attr.setMessage(null);
                }
                i.setUploadStatus(attr);
            }
        }
        childrenDBService.insertChildren(childrenInfos, userId);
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
            Cell identityCell = upRow.getCell(6);
            if (Objects.isNull(identityCell))
                continue;
            String identity = identityCell.getStringCellValue();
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

    private void saveFile(Workbook workbook) {
        DateTime nowDateTime = new DateTime();
        String dirPath = nowDateTime.toString("yyyyMMdd");
        String fileName = nowDateTime.toString("HHmmss") + ".xlsx";
        Path filePath = Path.of(RECORD_ROOT_DIR, dirPath, fileName);
        try {
            Files.createDirectories(filePath.getParent());
            try (FileOutputStream fileOutputStream = new FileOutputStream(filePath.toFile())) {
                workbook.write(fileOutputStream);
            }
        } catch (IOException e) {
            logger.error("保存用户文件时发生错误", e);
        }
    }

}
