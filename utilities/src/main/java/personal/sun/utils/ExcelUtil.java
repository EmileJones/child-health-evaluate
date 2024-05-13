package personal.sun.utils;

import org.apache.logging.log4j.util.Strings;
import org.apache.poi.ss.usermodel.*;
import personal.sun.utils.exception.NotAIntegerStr;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.Objects;

public class ExcelUtil {
    public static boolean isEmptyRow(Row row) {
        if (Objects.isNull(row))
            return true;
        for (int i = 0; i < row.getPhysicalNumberOfCells(); i++) {
            if (!isEmptyCell(row.getCell(i)))
                return false;
        }
        return true;
    }

    public static boolean isEmptyCell(Cell cell) {
        if (Objects.isNull(cell))
            return true;
        if (CellType.BLANK.equals(cell.getCellType()))
            return true;
        if (CellType.STRING.equals(cell.getCellType()) && Strings.isBlank(cell.getStringCellValue()))
            return true;
        return false;
    }

    public static boolean nonEmptyRow(Row row) {
        return !isEmptyRow(row);
    }

    public static boolean nonEmptyCell(Cell cell) {
        return !isEmptyCell(cell);
    }

    public static Float getFloat(Cell cell) {
        if (Objects.isNull(cell))
            return null;

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return (float) cell.getNumericCellValue();

        if (CellType.STRING.equals(cell.getCellType()) && !Strings.isBlank(cell.getStringCellValue()))
            return Float.parseFloat(cell.getStringCellValue());

        return null;
    }

    public static Double getDouble(Cell cell) {
        if (Objects.isNull(cell))
            return null;

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return cell.getNumericCellValue();

        if (CellType.STRING.equals(cell.getCellType()) && !Strings.isBlank(cell.getStringCellValue()))
            return Double.parseDouble(cell.getStringCellValue());

        return null;
    }

    public static Integer getInteger(Cell cell) {
        if (Objects.isNull(cell))
            return null;

        if (CellType.STRING.equals(cell.getCellType()) && !Strings.isBlank(cell.getStringCellValue()))
            return Integer.parseInt(cell.getStringCellValue());

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return (int) cell.getNumericCellValue();

        return null;
    }

    public static Date getDate(Cell cell) {
        if (Objects.isNull(cell))
            return null;

        if (CellType.STRING.equals(cell.getCellType()) && !Strings.isBlank(cell.getStringCellValue()))
            return DateUtil.parse(cell.getStringCellValue());

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return cell.getDateCellValue();

        return null;
    }

    public static String getString(Cell cell) {
        if (Objects.isNull(cell))
            return null;

        if (CellType.BLANK.equals(cell.getCellType()))
            return null;

        if (CellType.STRING.equals(cell.getCellType()))
            return cell.getStringCellValue().strip();

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return Double.toString(cell.getNumericCellValue()).strip();

        return null;
    }

    public static String getIntegerString(Cell cell) throws NotAIntegerStr {
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType()))
            return null;

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return Long.toString((long) cell.getNumericCellValue());


        if (CellType.STRING.equals(cell.getCellType())) {
            String str = cell.getStringCellValue().strip();
            if (!str.matches("\\d*"))
                throw new NotAIntegerStr(String.format("[ %s ] 不是一个整数", str));
            return str;
        }

        return null;
    }

    public static void copySheet(Sheet origin, Sheet target, Workbook targetWorkbook) {
        copyMergeRegion(origin, target);
        for (int i = 0; i < origin.getPhysicalNumberOfRows(); i++) {
            Row originRow = origin.getRow(i);
            if (isEmptyRow(originRow))
                continue;
            Row targetRow = target.createRow(i);
            copyRowStyle(originRow, targetRow, targetWorkbook);
            for (int j = 0; j < originRow.getPhysicalNumberOfCells(); j++) {
                Cell originCell = originRow.getCell(j);
                if (Objects.isNull(originCell))
                    continue;
                Cell targetCell = targetRow.createCell(j);
                copyCellStyle(originCell, targetCell, targetWorkbook);
                copyCellValue(originCell, targetCell);
            }
        }
    }

    public static void copyRowStyle(Row origin, Row target, Workbook targetWorkbook) {
        Objects.requireNonNull(origin);
        CellStyle targetRowCellStyle = Objects.requireNonNull(targetWorkbook).createCellStyle();
        if (Objects.nonNull(origin.getRowStyle()))
            targetRowCellStyle.cloneStyleFrom(origin.getRowStyle());
        Objects.requireNonNull(target).setRowStyle(targetRowCellStyle);
    }

    public static void copyCellStyle(Cell origin, Cell target, Workbook targetWorkbook) {
        Objects.requireNonNull(origin);
        CellStyle targetCellStyle = Objects.requireNonNull(targetWorkbook).createCellStyle();
        if (Objects.nonNull(origin.getCellStyle()))
            targetCellStyle.cloneStyleFrom(origin.getCellStyle());
        Objects.requireNonNull(target).setCellStyle(targetCellStyle);
    }

    public static void copyCellValue(Cell origin, Cell target) {
        Objects.requireNonNull(origin);
        Objects.requireNonNull(target);
        switch (origin.getCellType()) {
            case NUMERIC -> target.setCellValue(origin.getNumericCellValue());
            case STRING, BLANK -> target.setCellValue(origin.getStringCellValue());
            case BOOLEAN -> target.setCellValue(origin.getBooleanCellValue());
            case FORMULA -> target.setCellFormula(origin.getCellFormula());
        }
    }

    public static void copyMergeRegion(Sheet origin, Sheet target) {
        Objects.requireNonNull(origin);
        Objects.requireNonNull(target);

        for (int i = 0; i < origin.getNumMergedRegions(); i++) {
            target.addMergedRegion(origin.getMergedRegion(i));
        }
    }
}
