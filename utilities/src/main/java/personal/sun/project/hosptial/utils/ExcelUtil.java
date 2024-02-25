package personal.sun.project.hosptial.utils;

import org.apache.logging.log4j.util.Strings;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;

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

    public static String getIntegerString(Cell cell) {
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType()))
            return null;

        if (CellType.NUMERIC.equals(cell.getCellType()))
            return Long.toString((long) cell.getNumericCellValue());


        if (CellType.STRING.equals(cell.getCellType()))
            return cell.getStringCellValue();

        return null;
    }
}
