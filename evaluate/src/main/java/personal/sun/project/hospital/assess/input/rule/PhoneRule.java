package personal.sun.project.hospital.assess.input.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.input.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.utils.ExcelUtil;
import personal.sun.utils.PhoneUtil;
import personal.sun.utils.exception.NotAIntegerStr;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PhoneRule implements ValidRule {
    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> errorMessage = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), errorMessage);
        }

        if (errorMessage.isEmpty())
            return;

        throw new IllegalExcelFormatException("手机号错误", errorMessage);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> errorMessage) {
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row upRow = sheet.getRow(i);
            if (!InspectExcelUtil.haveChildIdentity(upRow))
                continue;
            requirePhoneOrEmpty(upRow.getCell(11), errorMessage);
        }
    }

    private boolean requirePhoneOrEmpty(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType()))
            return true;
        String phone;
        try {
            phone = ExcelUtil.getIntegerString(cell);
        } catch (NotAIntegerStr e) {
            invalidCells.add(new InvalidCoordinate(cell, "不是中国手机号"));
            return false;
        }

        if (Objects.nonNull(phone) && PhoneUtil.isChinesePhoneNumber(phone))
            return true;

        invalidCells.add(new InvalidCoordinate(cell, "不是中国手机号"));
        return false;
    }
}
