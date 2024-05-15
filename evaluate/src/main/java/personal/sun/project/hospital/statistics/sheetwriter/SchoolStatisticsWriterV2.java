package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.entity.statistics.Statistics;
import personal.sun.project.hospital.utils.HosipitalUtil;
import personal.sun.utils.ExcelUtil;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Objects;

public class SchoolStatisticsWriterV2 implements SheetWriter<Statistics> {
    private static Sheet template;

    private static Sheet getTemplate() {
        if (Objects.nonNull(template))
            return template;
        InputStream resourceAsStream = PatientsWriter.class.getClassLoader().getResourceAsStream("template/统计表（校）V2.xlsx");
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

        CellStyle cellStyle = targetWorkbook.createCellStyle();
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);

        data = data.stream().sorted((a,b) -> -HosipitalUtil.compareClassName(a.getClazz(), b.getClazz())).toList();
        int rowIndex = 3;
        for (Statistics e : data) {
            Row row = targetSheet.createRow(rowIndex);
            writeLine(e, row, cellStyle);
            rowIndex++;
        }
    }

    private void writeLine(Statistics datum, Row row, CellStyle cellStyle) {
        row.createCell(0).setCellValue(datum.getClazz());
        row.createCell(1).setCellValue(datum.getBodyStatistics().getShouldBeInspectedNum());
        row.createCell(2).setCellValue(datum.getBodyStatistics().getActuallyInspectedNum());

        row.createCell(3).setCellValue(datum.getBodyStatistics().getLowWeightNum());
        row.createCell(4).setCellValue(datum.getBodyStatistics().getGrowthRetardationNum());
        row.createCell(5).setCellValue(datum.getBodyStatistics().getLowBmiNum());
        row.createCell(6).setCellValue(datum.getBodyStatistics().getSuperBmiNum());
        row.createCell(7).setCellValue(datum.getBodyStatistics().getExtraSuperBmiNum());
        row.createCell(8).setCellValue(datum.getBodyStatistics().getMildAnemiaNum());
        row.createCell(9).setCellValue(datum.getBodyStatistics().getModerateToSevereAnemiaNum());

        row.createCell(10).setCellValue(datum.getOralStatusStatistics().getHaveDecayedToothNum());
        row.createCell(11).setCellValue(datum.getOralStatusStatistics().getOtherNum());
        row.createCell(12).setCellValue(datum.getSpiritStatusStatistics().getAbnormalSpiritNum());

        row.createCell(13).setCellValue(datum.getVisionStatusStatistics().getShouldBeInspectedNum());
        row.createCell(14).setCellValue(datum.getVisionStatusStatistics().getEyesightInspectNum());
        row.createCell(15).setCellValue(datum.getVisionStatusStatistics().getHypopsiaNum());
        row.createCell(16).setCellValue(datum.getVisionStatusStatistics().getGreatGapEyesightNum());
        row.createCell(17).setCellValue(datum.getVisionStatusStatistics().getRefractionInspectNum());
        row.createCell(18).setCellValue(datum.getVisionStatusStatistics().getShortsightednessNum());
        row.createCell(19).setCellValue(datum.getVisionStatusStatistics().getLongsightednessNum());
        row.createCell(20).setCellValue(datum.getVisionStatusStatistics().getAstigmatismNum());
        row.createCell(21).setCellValue(datum.getVisionStatusStatistics().getGreatGapRefractionNum());
        row.createCell(22).setCellValue(datum.getVisionStatusStatistics().getDeficiencyStoreOfLongsightednessNum());
        row.createCell(23).setCellValue(datum.getVisionStatusStatistics().getOtherVisionIllsNum());

        row.createCell(24).setCellValue(datum.getOtherIllsStatistics().getHaveOtherIllsNum());

        row.createCell(26).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getShouldBeInspectedNum());
        row.createCell(27).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getActuallyInspectedNum());
        row.createCell(28).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getLowWeightNum());
        row.createCell(29).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getGrowthRetardationNum());
        row.createCell(30).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getLowBmiNum());
        row.createCell(31).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getSuperBmiNum());
        row.createCell(32).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getExtraSuperBmiNum());
        row.createCell(33).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getMildAnemiaNum());
        row.createCell(34).setCellValue(datum.getUnderFiveYearsOldBodyStatistics().getModerateToSevereAnemiaNum());

        row.createCell(36).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getShouldBeInspectedNum());
        row.createCell(37).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getEyesightInspectNum());
        row.createCell(38).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getHypopsiaNum());
        row.createCell(39).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getGreatGapEyesightNum());
        row.createCell(40).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getRefractionInspectNum());
        row.createCell(41).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getShortsightednessNum());
        row.createCell(42).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getLongsightednessNum());
        row.createCell(43).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getAstigmatismNum());
        row.createCell(44).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getGreatGapRefractionNum());
        row.createCell(45).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getDeficiencyStoreOfLongsightednessNum());
        row.createCell(46).setCellValue(datum.getBetweenSixAndSevenYearsOldVisionStatusStatistics().getOtherVisionIllsNum());

        for (int i = 0; i < 25; i++)
            row.getCell(i).setCellStyle(cellStyle);
        for (int i = 26; i < 35; i++)
            row.getCell(i).setCellStyle(cellStyle);
        for (int i = 36; i <= 46; i++)
            row.getCell(i).setCellStyle(cellStyle);
    }
}
