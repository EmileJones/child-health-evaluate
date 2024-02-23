package personal.sun.project.hospital.statistics.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;

import java.util.Objects;

public class PatientExcelUtil {
    public static Cell getTitleCell(Sheet sheet){
        Objects.requireNonNull(sheet);
        return sheet.getRow(0).getCell(3);
    }

}
