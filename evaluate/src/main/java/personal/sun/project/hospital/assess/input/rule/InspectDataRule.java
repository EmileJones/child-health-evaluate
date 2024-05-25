package personal.sun.project.hospital.assess.input.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.input.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.utils.NumberUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class InspectDataRule implements ValidRule {
    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> invalidCells = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), invalidCells);
        }

        if (invalidCells.isEmpty())
            return;

        throw new IllegalExcelFormatException("体检数据错误", invalidCells);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> invalidCells) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {

            Row rowUp = sheet.getRow(i);
            Row rowDown = sheet.getRow(i + 1);

            if (!InspectExcelUtil.haveInspectData(rowUp, rowDown))
                continue;

            for (int j = 13; j <= 16; j++) {
                requireStringOrDoubleOrEmpty(rowUp.getCell(j), invalidCells);
            }

            for (int j = 17; j <= 18; j++) {
                requireStringOrEmpty(rowUp.getCell(j), invalidCells);
            }

            requireStringOrDoubleOrEmpty(rowUp.getCell(19), invalidCells);

            for (int j = 25; j < 28; j++) {
                requireStringOrDoubleOrEmpty(rowUp.getCell(j), invalidCells);
                requireStringOrDoubleOrEmpty(rowDown.getCell(j), invalidCells);
            }

            requireStringOrIntegerOrEmpty(rowUp.getCell(28), invalidCells);
            requireStringOrIntegerOrEmpty(rowDown.getCell(28), invalidCells);
        }
    }

    private boolean requireStringOrDoubleOrEmpty(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType()))
            return true;
        if (CellType.NUMERIC.equals(cell.getCellType()))
            return true;
        if (CellType.STRING.equals(cell.getCellType()) && NumberUtil.isDouble(cell.getStringCellValue()))
            return true;


        invalidCells.add(new InvalidCoordinate(cell, "不是文本或数字类型"));
        return false;
    }

    private boolean requireStringOrIntegerOrEmpty(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType()))
            return true;
        if (CellType.NUMERIC.equals(cell.getCellType()))
            return true;
        if (CellType.STRING.equals(cell.getCellType()) && NumberUtil.isInteger(cell.getStringCellValue()))
            return true;


        invalidCells.add(new InvalidCoordinate(cell, "不是文本或整数类型"));
        return false;
    }

    private boolean requireStringOrEmpty(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(cell))
            return true;

        if (CellType.STRING.equals(cell.getCellType()) || CellType.BLANK.equals(cell.getCellType()))
            return true;

        invalidCells.add(new InvalidCoordinate(cell, "不是文本类型"));
        return false;
    }
}
