package personal.sun.project.hospital.assess.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.utils.DateUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class DateRule implements ValidRule {
    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> invalidCells = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), invalidCells);
        }

        if (invalidCells.isEmpty())
            return;

        throw new IllegalExcelFormatException("日期错误", invalidCells);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> invalidCells) {
        int nowYear = DateUtil.getYear(new Date());
        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {

            Row rowUp = sheet.getRow(i);
            Row rowDown = sheet.getRow(i + 1);

            if (!InspectExcelUtil.haveInspectData(rowUp, rowDown))
                continue;

            requireDate(rowUp, nowYear, invalidCells);
        }
    }

    private boolean requireDate(Row row, int nowYear, List<InvalidCoordinate> invalidCells) {
        Cell cell = row.getCell(0);
        if (Objects.isNull(cell)) {
            cell = row.createCell(0);
            invalidCells.add(new InvalidCoordinate(cell, "日期不可以为空"));
            return false;
        }

        if (CellType.BLANK.equals(cell.getCellType())) {
            invalidCells.add(new InvalidCoordinate(cell, "日期不可以为空"));
            return false;
        }

        if (!CellType.NUMERIC.equals(cell.getCellType()) && !CellType.STRING.equals(cell.getCellType()))
            invalidCells.add(new InvalidCoordinate(cell, "非法的日期格式"));

        if (CellType.STRING.equals(cell.getCellType())) {
            String stringCellValue = cell.getStringCellValue();
            if (!DateUtil.isDateStr(stringCellValue)) {
                invalidCells.add(new InvalidCoordinate(cell, "非法的日期格式（ [2023/09/03] 为正确的日期格式 ）"));
                return false;
            }
            cell.setCellValue(DateUtil.parse(stringCellValue));
            cell.getCellStyle().setDataFormat((short) 0);
        }

        Date inspectDate = cell.getDateCellValue();

        if (DateUtil.getYear(inspectDate) != nowYear) {
            invalidCells.add(new InvalidCoordinate(cell, "只能传入" + nowYear + "年的数据"));
            return false;
        }

        return true;
    }
}
