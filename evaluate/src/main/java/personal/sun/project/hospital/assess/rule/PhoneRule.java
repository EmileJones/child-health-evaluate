package personal.sun.project.hospital.assess.rule;

import org.apache.logging.log4j.util.Strings;
import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.project.hosptial.utils.ExcelUtil;
import personal.sun.project.hosptial.utils.IdentityUtil;
import personal.sun.project.hosptial.utils.PhoneUtil;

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
            Row downRow = sheet.getRow(i + 1);
            if (!InspectExcelUtil.haveInspectData(upRow, downRow))
                continue;
            requirePhoneOrEmpty(upRow.getCell(11), errorMessage);
        }
    }

    private boolean requirePhoneOrEmpty(Cell cell, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType()))
            return true;

        String phone = ExcelUtil.getIntegerString(cell);

        if (Objects.nonNull(phone) && PhoneUtil.isChinesePhoneNumber(phone))
            return true;

        invalidCells.add(new InvalidCoordinate(cell, "不是中国手机号"));
        return false;
    }
}
