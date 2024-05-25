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

public class WeightRule implements ValidRule {
    private static final double MIN_WEIGHT = 7;
    private static final double MAX_WEIGHT = 50;
    private static final int WEIGHT_CELL_INDEX = 14;

    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> errorMessage = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), errorMessage);
        }

        if (errorMessage.isEmpty())
            return;

        throw new IllegalExcelFormatException("体重不正确", errorMessage);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> errorMessage) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            if (!InspectExcelUtil.haveChildIdentity(upRow))
                continue;
            checkCell(upRow.getCell(WEIGHT_CELL_INDEX), errorMessage);
        }
    }

    private void checkCell(Cell cell, List<InvalidCoordinate> errorMessage) {
        if (ExcelUtil.isEmptyCell(cell))
            return;
        try {
            Double weight = ExcelUtil.getDouble(cell);
            if (Objects.isNull(weight))
                return;
            if (weight < MIN_WEIGHT || weight > MAX_WEIGHT)
                errorMessage.add(new InvalidCoordinate(cell, String.format("体重不在[%.0fkg]到[%.0fkg]之间", MIN_WEIGHT, MAX_WEIGHT)));
        } catch (NumberFormatException e) {
            errorMessage.add(new InvalidCoordinate(cell, "体重不是一个合法的数字"));
        }
    }
}
