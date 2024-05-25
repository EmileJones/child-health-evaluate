package personal.sun.project.hospital.assess.input.rule;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import personal.sun.project.hospital.assess.input.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.utils.ExcelUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class HbRule implements ValidRule {
    private static final double MIN_HB = 60;
    private static final double MAX_HB = 180;
    private static final int HB_CELL_INDEX = 19;

    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> errorMessage = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), errorMessage);
        }

        if (errorMessage.isEmpty())
            return;

        throw new IllegalExcelFormatException("HB不正确", errorMessage);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> errorMessage) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            if (!InspectExcelUtil.haveChildIdentity(upRow))
                continue;
            checkCell(upRow.getCell(HB_CELL_INDEX), errorMessage);
        }
    }

    private void checkCell(Cell cell, List<InvalidCoordinate> errorMessage) {
        if (ExcelUtil.isEmptyCell(cell))
            return;
        try {
            Double hb = ExcelUtil.getDouble(cell);
            if (Objects.isNull(hb))
                return;
            if (hb < MIN_HB || hb > MAX_HB)
                errorMessage.add(new InvalidCoordinate(cell, String.format("HB不在[%.0fg/L]到[%.0fg/L]之间", MIN_HB, MAX_HB)));
        } catch (NumberFormatException e) {
            errorMessage.add(new InvalidCoordinate(cell, "HB不是一个合法的数字"));
        }
    }
}
