package personal.sun.project.hospital.assess.util;

import org.apache.poi.ss.usermodel.Row;
import personal.sun.project.hosptial.utils.ExcelUtil;

import java.util.Objects;

public class InspectExcelUtil {
    public static boolean haveInspectData(Row upRow, Row downRow) {
        if (Objects.isNull(upRow) || Objects.isNull(downRow))
            return false;

        for (int j = 13; j <= 19; j++) {
            if (!ExcelUtil.isEmptyCell(upRow.getCell(j)))
                return true;
        }
        if (haveInsightData(upRow, downRow))
            return true;
        if (!ExcelUtil.isEmptyCell(upRow.getCell(31)))
            return true;
        return false;
    }

    public static boolean haveInsightData(Row upRow, Row downRow) {
        if (Objects.isNull(upRow) || Objects.isNull(downRow))
            return false;
        for (int j = 25; j <= 28; j++) {
            if (!ExcelUtil.isEmptyCell(upRow.getCell(j)))
                return true;
            if (!ExcelUtil.isEmptyCell(downRow.getCell(j)))
                return true;
        }
        return false;
    }

    public static boolean haveWholeInsightDataExceptAxis(Row upRow, Row downRow) {
        if (Objects.isNull(upRow) || Objects.isNull(downRow))
            return false;
        for (int j = 25; j <= 27; j++) {
            if (ExcelUtil.isEmptyCell(upRow.getCell(j)))
                return false;
            if (ExcelUtil.isEmptyCell(downRow.getCell(j)))
                return false;
        }
        return true;
    }
}
