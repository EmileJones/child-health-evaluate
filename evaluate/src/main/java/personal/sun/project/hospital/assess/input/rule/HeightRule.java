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

public class HeightRule implements ValidRule {
    private static final double MIN_HEIGHT = 70;
    private static final double MAX_HEIGHT = 150;
    private static final int HEIGHT_CELL_INDEX = 13;

    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> errorMessage = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), errorMessage);
        }

        if (errorMessage.isEmpty())
            return;

        throw new IllegalExcelFormatException("身高不正确", errorMessage);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> errorMessage) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            if (!InspectExcelUtil.haveChildIdentity(upRow))
                continue;
            checkCell(upRow.getCell(HEIGHT_CELL_INDEX), errorMessage);
        }
    }

    private void checkCell(Cell cell, List<InvalidCoordinate> errorMessage) {
        if (ExcelUtil.isEmptyCell(cell))
            return;
        try {
            Double height = ExcelUtil.getDouble(cell);
            if (Objects.isNull(height))
                return;
            if (height < MIN_HEIGHT || height > MAX_HEIGHT)
                errorMessage.add(new InvalidCoordinate(cell, String.format("身高不在[%.0fcm]到[%.0fcm]之间", MIN_HEIGHT, MAX_HEIGHT)));
        } catch (NumberFormatException e) {
            errorMessage.add(new InvalidCoordinate(cell, "身高不是一个合法的数字"));
        }
    }
}
