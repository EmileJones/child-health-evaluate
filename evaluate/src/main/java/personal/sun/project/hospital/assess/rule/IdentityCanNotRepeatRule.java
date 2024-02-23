package personal.sun.project.hospital.assess.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.ValidRule;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.project.hosptial.utils.ExcelUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * @author sunhongfei
 */
public class IdentityCanNotRepeatRule implements ValidRule {

    @Override
    public void isValid(Workbook workbook) {
        Set<String> identitiesSet = new HashSet<>();
        List<InvalidCoordinate> repeatedIdentities = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), identitiesSet, repeatedIdentities);
        }

        if (repeatedIdentities.isEmpty())
            return;

        throw new IllegalExcelFormatException("身份证有重复", repeatedIdentities);
    }

    private void checkSheet(Sheet sheet, Set<String> identitiesSet, List<InvalidCoordinate> repeatedIdentities) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row row = sheet.getRow(i);
            if (ExcelUtil.isEmptyRow(row))
                continue;
            Cell cell = row.getCell(6);
            if (!CellType.STRING.equals(cell.getCellType()))
                return;
            String identity = cell.getStringCellValue();
            if (identitiesSet.contains(identity))
                repeatedIdentities.add(new InvalidCoordinate(cell, String.format("身份证[ %s ]重复", identity)));
            identitiesSet.add(identity);
        }
    }
}
