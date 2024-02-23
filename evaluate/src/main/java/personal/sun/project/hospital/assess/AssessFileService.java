package personal.sun.project.hospital.assess;


import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.assess.rule.AgeRule;
import personal.sun.project.hospital.assess.rule.CellFormatRule;
import personal.sun.project.hospital.assess.rule.CorrespondIdentityAndGenderRule;
import personal.sun.project.hospital.assess.rule.IdentityCanNotRepeatRule;
import personal.sun.project.hospital.entity.AssessResult;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.exception.CanNotBeResolvedException;
import personal.sun.project.hospital.service.IAssessFileService;
import personal.sun.project.hospital.service.IAssessService;
import personal.sun.project.hospital.utils.DatumConverter;
import personal.sun.project.hosptial.utils.ExcelUtil;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class AssessFileService implements IAssessFileService {

    @Autowired
    private IAssessService assessService;

    @Override
    public InputStream assessFile(InputStream excelInputStream) {
        Workbook workbook;
        try {
            workbook = WorkbookFactory.create(excelInputStream);
        } catch (IOException e) {
            throw new CanNotBeResolvedException(e);
        }
        ExcelReader excelReader = new ExcelReader(workbook);
        excelReader.register(new CellFormatRule());
        excelReader.register(new IdentityCanNotRepeatRule());
        excelReader.register(new CorrespondIdentityAndGenderRule());
        excelReader.register(new AgeRule());
        // 得到学生数据
        List<ChildInformation> childrenInfo = excelReader.getAllChildrenInfo();
        // 评估
        assessService.assessChildren(childrenInfo);
        // 写入结果
        writeResultToExcel(workbook, childrenInfo);
        return convertWorkbookToInputStream(workbook);
    }

    private InputStream convertWorkbookToInputStream(Workbook workbook) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            workbook.write(byteArrayOutputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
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
            upRow.getCell(2).setCellValue(DatumConverter.ageToString(inspectInformation.getAgeMonth()));
            upRow.getCell(20).setCellValue(assessResult.getAgeHeight());
            upRow.getCell(21).setCellValue(assessResult.getAgeWeight());
            upRow.getCell(22).setCellValue(assessResult.getHeightWeight());
            upRow.getCell(23).setCellValue(assessResult.getHb());
            upRow.getCell(29).setCellValue(Objects.nonNull(assessResult.getEyesight()) ? String.join(",", assessResult.getEyesight()) : null);
            upRow.getCell(30).setCellValue(Objects.nonNull(assessResult.getRefraction()) ? String.join(",", assessResult.getRefraction()) : null);
        }
    }
}
