package personal.sun.project.hospital.assess.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;

import java.util.ArrayList;
import java.util.List;

/**
 * @author sunhongfei
 */
public class CorrespondIdentityAndGenderRule implements ValidRule {
    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> notCorrespond = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), notCorrespond);
        }

        if (notCorrespond.isEmpty())
            return;

        throw new IllegalExcelFormatException("身份证和性别不符", notCorrespond);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> notCorrespond) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            Row downRow = sheet.getRow(i + 1);
            if (!InspectExcelUtil.haveInspectData(upRow, downRow))
                continue;
            Cell identityCell = upRow.getCell(6);
            Cell genderCell = upRow.getCell(4);
            String identity = identityCell.getStringCellValue();
            String gender = genderCell.getStringCellValue();
            char genderNumber = identity.charAt(16);
            if (genderNumber % 2 == 1 && "男".equals(gender) || genderNumber % 2 == 0 && "女".equals(gender))
                continue;
            notCorrespond.add(new InvalidCoordinate(upRow, "身份证和性别不匹配"));
        }
    }
}
