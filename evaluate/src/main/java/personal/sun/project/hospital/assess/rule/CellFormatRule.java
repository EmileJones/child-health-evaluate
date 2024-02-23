package personal.sun.project.hospital.assess.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.project.hosptial.utils.ExcelUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * @author sunhongfei
 */
public class CellFormatRule implements ValidRule {

    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> invalidCells = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), invalidCells);
        }

        if (invalidCells.isEmpty())
            return;

        throw new IllegalExcelFormatException("上传文件的数据格式不正确", invalidCells);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> invalidCells) {
        requireTitle(sheet.getRow(0).getCell(3), invalidCells);


        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {

            Row rowUp = sheet.getRow(i);
            Row rowDown = sheet.getRow(i + 1);

            if (!InspectExcelUtil.haveInspectData(rowUp, rowDown))
                continue;
            requireDate(rowUp.getCell(0), invalidCells);


            for (int j = 3; j <= 5; j++) {
                requireString(rowUp.getCell(j), invalidCells);
            }

            requireIdentity(rowUp.getCell(6), invalidCells);

            for (int j = 7; j <= 12; j++) {
                requireString(rowUp.getCell(j), invalidCells);
            }
            for (int j = 13; j <= 16; j++) {
                requireNumberOrStringOrEmpty(rowUp.getCell(j), invalidCells);
            }

            for (int j = 17; j <= 18; j++) {
                requireString(rowUp.getCell(j), invalidCells);
            }

            requireNumberOrStringOrEmpty(rowUp.getCell(19), invalidCells);

            for (int j = 25; j <= 28; j++) {
                requireNumberOrStringOrEmpty(rowUp.getCell(j), invalidCells);
                requireNumberOrStringOrEmpty(rowDown.getCell(j), invalidCells);
            }

            requireString(rowUp.getCell(31), invalidCells);

        }
    }

    private boolean requireTitle(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (requireString(cell, invalidCells) && cell.getStringCellValue().matches(".*?年.*?幼儿园.*?班儿童体检登记表"))
            return true;
        invalidCells.add(new InvalidCoordinate(cell, "标题格式错误，应为[__年__幼儿园__班儿童体检登记表]"));
        return false;
    }

    private boolean requireNumber(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (CellType.BLANK.equals(cell.getCellType()))
            return true;
        if (CellType.NUMERIC.equals(cell.getCellType()))
            return true;
        invalidCells.add(new InvalidCoordinate(cell, "不是数值类型"));
        return false;
    }

    private boolean requireString(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (CellType.STRING.equals(cell.getCellType()) || CellType.BLANK.equals(cell.getCellType()))
            return true;
        invalidCells.add(new InvalidCoordinate(cell, "不是文本类型"));
        return false;
    }

    private boolean requireNumberOrStringOrEmpty(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(cell))
            return true;
        if (CellType.NUMERIC.equals(cell.getCellType()) || CellType.STRING.equals(cell.getCellType()) || CellType.BLANK.equals(cell.getCellType()))
            return true;
        invalidCells.add(new InvalidCoordinate(cell, "不是数字或文本类型"));
        return false;
    }

    private boolean requireDate(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType())) {
            invalidCells.add(new InvalidCoordinate(cell, "日期不可以为空"));
            return false;
        }

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return true;
        if (CellType.STRING.equals(cell.getCellType())) {
            String stringCellValue = cell.getStringCellValue();
            if (stringCellValue.matches("(\\d{4})/(0[1-9]|1[0-2])/(0[1-9]|[12][0-9]|3[01])") ||
                    stringCellValue.matches("(\\d{4})-(0[1-9]|1[0-2])-(0[1-9]|[12][0-9]|3[01])") ||
                    stringCellValue.matches("(\\d{4}).(0[1-9]|1[0-2]).(0[1-9]|[12][0-9]|3[01])"))
                return true;
        }
        invalidCells.add(new InvalidCoordinate(cell, "非法的日期格式（ [2023/09/03] 为正确的日期格式 ）"));
        return false;
    }

    private boolean requireNonEmpty(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (!CellType.BLANK.equals(cell.getCellType()))
            return true;
        invalidCells.add(new InvalidCoordinate(cell, "不可以是空单元格"));
        return false;
    }

    private boolean requireIdentity(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (!requireString(cell, invalidCells))
            return false;
        if (cell.getStringCellValue().length() != 18) {
            invalidCells.add(new InvalidCoordinate(cell, "身份证格式错误，不是18位"));
            return false;
        }
        return true;
    }
}
