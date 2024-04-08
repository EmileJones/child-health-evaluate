package personal.sun.project.hospital.assess;


import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.assess.rule.*;
import personal.sun.project.hospital.entity.inspect.AssessResult;
import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.inspect.InspectInformation;
import personal.sun.project.hospital.exception.CanNotBeResolvedException;
import personal.sun.project.hospital.service.IAssessFileService;
import personal.sun.project.hospital.service.IAssessService;
import personal.sun.project.hospital.service.IChildrenDBService;
import personal.sun.project.hospital.utils.HosipitalUtil;
import personal.sun.utils.ExcelUtil;

import java.io.IOException;
import java.io.InputStream;
import java.security.PrivilegedAction;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.stream.Collectors;

@Service
public class AssessFileService implements IAssessFileService {

    @Autowired
    private IAssessService assessService;
    @Autowired
    private IChildrenDBService childrenDBService;

    @Override
    public InputStream assessFile(InputStream excelInputStream, Long userId) {
        Workbook workbook;
        try {
            workbook = WorkbookFactory.create(excelInputStream);
        } catch (IOException e) {
            throw new CanNotBeResolvedException(e);
        }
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
        return ExcelUtil.workbookToInputstream(workbook);
    }


    private void writeResultToExcel(Workbook workbook, List<ChildInformation> data) {
        Map<String, ChildInformation> identityMapChildInformation = data.stream()
                .collect(Collectors.toMap(datum -> datum.getIdentity(), datum -> datum));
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
}
