package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.entity.statistics.Statistics;
import personal.sun.utils.ExcelUtil;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Objects;

public class SchoolStatisticsWriter implements SheetWriter<Statistics> {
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
    public void write(Collection<Statistics> data, Sheet targetSheet, Workbook targetWorkbook) {
        Objects.requireNonNull(data);
        Objects.requireNonNull(targetSheet);
        Objects.requireNonNull(targetWorkbook);

        ExcelUtil.copySheet(getTemplate(), targetSheet, targetWorkbook);
        Statistics next = data.iterator().next();
        writeTitle(targetSheet, next.getYear(), next.getSchool());

        int rowIndex = 3;
        for (Statistics e : data) {
            Row row = targetSheet.createRow(rowIndex);
            writeLine(e, row);
            rowIndex++;
        }
    }

    private void writeLine(Statistics datum, Row row) {
        row.createCell(0).setCellValue(datum.getClazz());
        row.createCell(1).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getShouldBeInspectedNum());
        row.createCell(2).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getActuallyInspectedNum());

        if (datum.getUnderSevenYearsOldBodyStatistics().getShouldBeInspectedNum() != 0)
            row.createCell(3).setCellValue(String.format("%.2f%%", datum.getUnderSevenYearsOldBodyStatistics().getActuallyInspectedNum().doubleValue() / datum.getUnderSevenYearsOldBodyStatistics().getShouldBeInspectedNum().doubleValue() * 100));

        row.createCell(4).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getLowWeightNum());
        row.createCell(5).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getGrowthRetardationNum());
        row.createCell(6).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getLowBmiNum());
        row.createCell(7).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getSuperBmiNum());
        row.createCell(8).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getExtraSuperBmiNum());
        row.createCell(9).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getMildAnemiaNum());
        row.createCell(10).setCellValue(datum.getUnderSevenYearsOldBodyStatistics().getModerateToSevereAnemiaNum());

        row.createCell(11).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getShouldBeInspectedNum());
        row.createCell(12).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getActuallyInspectedNum());
        row.createCell(13).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getLowWeightNum());
        row.createCell(14).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getGrowthRetardationNum());
        row.createCell(15).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getLowBmiNum());
        row.createCell(16).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getSuperBmiNum());
        row.createCell(17).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getExtraSuperBmiNum());
        row.createCell(18).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getMildAnemiaNum());
        row.createCell(19).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getModerateToSevereAnemiaNum());

        row.createCell(20).setCellValue(datum.getSpiritStatusStatistics().getAbnormalSpiritNum());
        row.createCell(21).setCellValue(datum.getOralStatusStatistics().getHaveDecayedToothNum());
        row.createCell(22).setCellValue(datum.getOralStatusStatistics().getOtherNum());

        row.createCell(23).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getShouldBeInspectedNum());
        row.createCell(24).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getEyesightInspectNum());
        row.createCell(25).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getRefractionInspectNum());
        row.createCell(26).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getHypopsiaNum());
        row.createCell(27).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getGreatGapEyesightNum());
        row.createCell(28).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getShortsightednessNum());
        row.createCell(29).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getLongsightednessNum());
        row.createCell(30).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getAstigmatismNum());
        row.createCell(31).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getGreatGapRefractionNum());
        row.createCell(32).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getDeficiencyStoreOfLongsightednessNum());
        row.createCell(33).setCellValue(datum.getUnderSevenYearsOldVisionStatusStatistics().getOtherVisionIllsNum());

        row.createCell(34).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getShouldBeInspectedNum());
        row.createCell(35).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getEyesightInspectNum());
        row.createCell(36).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getRefractionInspectNum());
        row.createCell(37).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getHypopsiaNum());
        row.createCell(38).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getGreatGapEyesightNum());
        row.createCell(39).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getShortsightednessNum());
        row.createCell(40).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getLongsightednessNum());
        row.createCell(41).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getAstigmatismNum());
        row.createCell(42).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getGreatGapRefractionNum());
        row.createCell(43).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getDeficiencyStoreOfLongsightednessNum());
        row.createCell(44).setCellValue(datum.getUnderSixYearsOldVisionStatusStatistics().getOtherVisionIllsNum());

        row.createCell(45).setCellValue(datum.getOtherIllsStatistics().getHaveOtherIllsNum());
    }
}
