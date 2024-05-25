package personal.sun.project.hospital.assess.input.rule;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.assess.input.ValidRule;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.utils.ExcelUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TitleRule implements ValidRule {

    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> invalidCells = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), invalidCells);
        }

        if (invalidCells.isEmpty())
            return;

        throw new IllegalExcelFormatException("标题错误", invalidCells);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> invalidCells) {
        Cell titleCell = sheet.getRow(0).getCell(3);
        if (Objects.isNull(titleCell) || !CellType.STRING.equals(titleCell.getCellType())) {
            invalidCells.add(new InvalidCoordinate(titleCell, "标题不能为空"));
            return;
        }

        if (ExcelUtil.getString(titleCell).matches(".*?年.*?幼儿园.*?班儿童体检登记表"))
            return;

        if (ExcelUtil.getString(titleCell).matches(".*?年.*?幼儿园.*?班儿童体检登记表[（|(]非所辖[）|)]"))
            return;

        if (ExcelUtil.getString(titleCell).matches(".*?年[春|秋]季儿童入托体检登记表"))
            return;


        invalidCells.add(new InvalidCoordinate(titleCell, "标题格式错误，应为[__年__幼儿园__班儿童体检登记表]或者[___年___季儿童入托体检登记表]或者[__年__幼儿园__班儿童体检登记表(非所辖)]"));
    }

}
