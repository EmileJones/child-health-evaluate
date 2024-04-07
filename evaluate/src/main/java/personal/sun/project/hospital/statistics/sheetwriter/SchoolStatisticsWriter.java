package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import personal.sun.project.hospital.entity.BodyStatusStatistics;
import personal.sun.project.hospital.entity.Statistics;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;

public class SchoolStatisticsWriter implements SheetWriter<Map.Entry<String, Statistics>> {
    private static Sheet template;

    private static Sheet getTemplate() {
        if (Objects.nonNull(template))
            return template;
        InputStream resourceAsStream = PatientsWriter.class.getClassLoader().getResourceAsStream("template/统计表（校）.xlsx");
        try {
            Objects.requireNonNull(resourceAsStream);
            Workbook workbook = WorkbookFactory.create(resourceAsStream);
            template = workbook.getSheetAt(0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return template;
    }

    private void writeTitle(Sheet target, Integer year, String schoolName) {
        Cell titleCell = target.getRow(0).getCell(0);
        titleCell.setCellValue(String.format(titleCell.getStringCellValue(), year, schoolName));
    }

    @Override
    public void write(Collection<Map.Entry<String, Statistics>> data, Sheet targetSheet, Workbook targetWorkbook) {
        Objects.requireNonNull(data);
        Objects.requireNonNull(targetSheet);
        Objects.requireNonNull(targetWorkbook);


    }

}
