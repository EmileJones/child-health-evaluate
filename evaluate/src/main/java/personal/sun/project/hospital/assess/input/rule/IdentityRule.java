package personal.sun.project.hospital.assess.input.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.input.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.utils.ExcelUtil;
import personal.sun.utils.IdentityUtil;

import java.util.*;

/**
 * @author sunhongfei
 */
public class IdentityRule implements ValidRule {

    @Override
    public void isValid(Workbook workbook) {
        Set<String> identitiesSet = new HashSet<>();
        List<InvalidCoordinate> repeatedIdentities = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), identitiesSet, repeatedIdentities);
        }

        if (repeatedIdentities.isEmpty())
            return;

        throw new IllegalExcelFormatException("身份证有问题", repeatedIdentities);
    }

    private void checkSheet(Sheet sheet, Set<String> identitiesSet, List<InvalidCoordinate> repeatedIdentities) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            Row downRow = sheet.getRow(i + 1);
            if (!InspectExcelUtil.haveChildIdentity(upRow) && !InspectExcelUtil.haveInspectData(upRow, downRow))
                continue;

            Cell cell = upRow.getCell(6);
            if (Objects.isNull(cell)) {
                cell = upRow.createCell(6);
                repeatedIdentities.add(new InvalidCoordinate(cell, String.format("身份证不能为空")));
                continue;
            }

            if (CellType.BLANK.equals(cell.getCellType())) {
                repeatedIdentities.add(new InvalidCoordinate(cell, String.format("身份证不能为空")));
                continue;
            }

            if (!CellType.STRING.equals(cell.getCellType())) {
                repeatedIdentities.add(new InvalidCoordinate(cell, String.format("身份证必须为文本格式")));
                continue;
            }

            String identity = cell.getStringCellValue().strip();
            if (IdentityUtil.nonIdentity(identity)) {
                repeatedIdentities.add(new InvalidCoordinate(cell, String.format("错误的身份证[ %s ]", identity)));
                continue;
            }
            identity = IdentityUtil.regulate(cell.getStringCellValue());

            char genderNumber = identity.charAt(16);
            String gender = ExcelUtil.getString(upRow.getCell(4));
            if (Objects.isNull(gender)) {
                repeatedIdentities.add(new InvalidCoordinate(upRow, "性别不能为空"));
                continue;
            }

            if (!("男".equals(gender) && genderNumber % 2 == 1 || "女".equals(gender) && genderNumber % 2 == 0))
                repeatedIdentities.add(new InvalidCoordinate(upRow, "性别与身份证不对应"));

            if (identitiesSet.contains(identity))
                repeatedIdentities.add(new InvalidCoordinate(cell, String.format("身份证[ %s ]已出现过", identity)));
            identitiesSet.add(identity);

            cell.setCellValue(identity);
        }
    }
}
