package personal.sun.project.hospital.assess.input.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.input.ValidRule;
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
            Row rowDown = sheet.getRow(i);

            if (InspectExcelUtil.haveInspectData(rowUp, rowDown))
                requireDate(rowUp, nowYear, invalidCells);
            else
                requireEmpty(rowUp, invalidCells);
        }
    }

    private boolean requireEmpty(Row row, List<InvalidCoordinate> invalidCells) {
        if (Objects.isNull(row))
            return true;
        Cell cell = row.getCell(0);
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType()))
            return true;
        invalidCells.add(new InvalidCoordinate(cell, "日期应该为空"));
        return false;
    }

    private boolean requireDate(Row row, int nowYear, List<InvalidCoordinate> invalidCells) {
        Cell cell = row.getCell(0);
        if (Objects.isNull(cell) || CellType.BLANK.equals(cell.getCellType())) {
            invalidCells.add(new InvalidCoordinate(cell, "日期不能为空"));
            return false;
        }

        if (!CellType.NUMERIC.equals(cell.getCellType()) && !CellType.STRING.equals(cell.getCellType())) {
            invalidCells.add(new InvalidCoordinate(cell, "非法的日期格式"));
            return false;
        }

        if (CellType.NUMERIC.equals(cell.getCellType())) {
            Date inspectTime = cell.getDateCellValue();
            cell.setCellValue(DateUtil.formatDate(inspectTime));
        }

        if (!DateUtil.isDateStr(cell.getStringCellValue())) {
            invalidCells.add(new InvalidCoordinate(cell, "非法的日期格式（ [2023/09/03] 为正确的日期格式 ）"));
            return false;
        }

        Date inspectDate = DateUtil.parse(cell.getStringCellValue());

        if (DateUtil.getYear(inspectDate) != nowYear) {
            invalidCells.add(new InvalidCoordinate(cell, "只能传入" + nowYear + "年的数据"));
            return false;
        }

        return true;
    }
}
