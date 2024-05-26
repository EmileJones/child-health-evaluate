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

public class ToothRule implements ValidRule {
    private static final int MIN_DECAYED_TOOTH_NUM = 0;
    private static final int MIN_TOOTH_NUM = 16;
    private static final int MAX_TOOTH_NUM = 26;
    private static final int TOOTH_NUM_CELL_INDEX = 15;
    private static final int DECAYED_TOOTH_NUM_CELL_INDEX = 16;

    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> errorMessage = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), errorMessage);
        }

        if (errorMessage.isEmpty())
            return;

        throw new IllegalExcelFormatException("牙齿数量不正确", errorMessage);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> errorMessage) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            if (!InspectExcelUtil.haveChildIdentity(upRow))
                continue;
            checkCell(upRow.getCell(TOOTH_NUM_CELL_INDEX), upRow.getCell(DECAYED_TOOTH_NUM_CELL_INDEX), errorMessage);
        }
    }

    private void checkCell(Cell toothNumCell, Cell decayedToothNumCell, List<InvalidCoordinate> errorMessage) {
        if (ExcelUtil.isEmptyCell(toothNumCell))
            return;
        try {
            Integer toothNum = ExcelUtil.getInteger(toothNumCell);
            Integer decayedToothNum = ExcelUtil.getInteger(decayedToothNumCell);
            if (Objects.isNull(toothNum))
                return;
            if (toothNum < MIN_TOOTH_NUM || toothNum > MAX_TOOTH_NUM)
                errorMessage.add(new InvalidCoordinate(toothNumCell, String.format("牙齿数量不在[%d个]到[%d个]之间", MIN_TOOTH_NUM, MAX_TOOTH_NUM)));
            if (Objects.isNull(decayedToothNum))
                return;
            if (decayedToothNum < MIN_DECAYED_TOOTH_NUM || decayedToothNum > toothNum)
                errorMessage.add(new InvalidCoordinate(decayedToothNumCell, String.format("龋齿数量不在[%d个]到[%d个]之间", MIN_DECAYED_TOOTH_NUM, toothNum)));
        } catch (NumberFormatException e) {
            errorMessage.add(new InvalidCoordinate(toothNumCell, "牙齿不是一个合法的整数"));
        }
    }
}
