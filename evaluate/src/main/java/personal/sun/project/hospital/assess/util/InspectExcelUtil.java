package personal.sun.project.hospital.assess.util;

import org.apache.poi.ss.usermodel.Row;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.utils.ExcelUtil;

import java.util.Objects;
import java.util.Optional;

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

        for (int j = 31; j <= 32; j++) {
            if (!ExcelUtil.isEmptyCell(upRow.getCell(j)))
                return true;
        }

        return false;
    }

    public static boolean haveChildInformation(Row upRow) {
        if (Objects.isNull(upRow))
            return false;

        if (!ExcelUtil.isEmptyCell(upRow.getCell(6)))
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

    public static Optional<InspectType> getInspectType(String title) {
        if (Objects.isNull(title))
            return Optional.empty();

        if (title.matches(".*?年.*?幼儿园.*?班儿童体检登记表"))
            return Optional.of(InspectType.IN_RANGE);

        if (title.matches(".*?年.*?幼儿园.*?班儿童体检登记表[(|（]非所辖[)|）]"))
            return Optional.of(InspectType.NOT_IN_RANGE);

        if (title.matches(".*?年[春|秋]季儿童入托体检登记表"))
            return Optional.of(InspectType.PREVIEW_INSPECT);

        return Optional.empty();
    }
}
