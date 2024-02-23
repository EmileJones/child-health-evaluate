package personal.sun.project.hospital.assess.rule;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.joda.time.DateTime;
import org.joda.time.Months;
import personal.sun.project.hospital.assess.ValidRule;
import personal.sun.project.hospital.assess.util.InspectExcelUtil;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.exception.entity.InvalidCoordinate;
import personal.sun.project.hosptial.utils.ExcelUtil;
import personal.sun.project.hosptial.utils.IdentityUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AgeRule implements ValidRule {
    @Override
    public void isValid(Workbook workbook) {
        List<InvalidCoordinate> invalidCells = new ArrayList<>();

        for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
            checkSheet(workbook.getSheetAt(i), invalidCells);
        }

        if (invalidCells.isEmpty())
            return;

        throw new IllegalExcelFormatException("年龄不正确", invalidCells);
    }

    private void checkSheet(Sheet sheet, List<InvalidCoordinate> invalidCells) {

        for (int i = 3; i < sheet.getPhysicalNumberOfRows(); i += 2) {
            Row rowUp = sheet.getRow(i);
            Row rowDown = sheet.getRow(i + 1);


            if (!InspectExcelUtil.haveInspectData(rowUp, rowDown))
                continue;

            Cell inspectTimeCell = rowUp.getCell(0);
            Cell identityCell = rowUp.getCell(6);

            Date inspectTime = ExcelUtil.getDate(inspectTimeCell);
            Date birthday = IdentityUtil.getBirthday(ExcelUtil.getString(identityCell));

            Months months = Months.monthsBetween(new DateTime(birthday), new DateTime(inspectTime));
            if (months.getMonths() < 0)
                invalidCells.add(new InvalidCoordinate(rowUp, "体检日期不能早于出生日期"));

            if (months.getMonths() >= 7 * 12)
                invalidCells.add(new InvalidCoordinate(rowUp, "儿童年龄大于7岁"));
        }
    }
}
