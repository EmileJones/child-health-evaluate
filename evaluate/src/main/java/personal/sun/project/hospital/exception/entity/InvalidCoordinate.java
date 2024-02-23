package personal.sun.project.hospital.exception.entity;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;

public class InvalidCoordinate {
    private final String sheetName;
    private final Integer rowIndex;
    private final Integer colIndex;
    private final String message;

    public InvalidCoordinate(Cell cell, String message) {
        this.rowIndex = cell.getRowIndex();
        this.colIndex = cell.getColumnIndex();
        this.sheetName = cell.getSheet().getSheetName();
        this.message = message;
    }

    public InvalidCoordinate(Row row, String message) {
        this.rowIndex = row.getRowNum();
        this.colIndex = null;
        this.sheetName = row.getSheet().getSheetName();
        this.message = message;
    }


    public Integer getRowIndex() {
        return rowIndex;
    }

    public Integer getColIndex() {
        return colIndex;
    }

    public String getMessage() {
        return message;
    }

    public String getSheetName() {
        return sheetName;
    }

    @Override
    public String toString() {
        return "InvalidCoordinate{" +
                "sheetName='" + sheetName + '\'' +
                ", rowIndex=" + rowIndex +
                ", colIndex=" + colIndex +
                ", message='" + message + '\'' +
                '}';
    }
}
