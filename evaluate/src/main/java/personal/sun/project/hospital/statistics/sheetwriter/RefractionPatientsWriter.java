package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import personal.sun.project.hospital.entity.patient.RefractionPatient;
import personal.sun.project.hospital.utils.HosipitalUtil;
import personal.sun.utils.DateUtil;
import personal.sun.utils.ExcelUtil;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Objects;

public class RefractionPatientsWriter implements SheetWriter<RefractionPatient> {
    private static Sheet template;

    private static Sheet getTemplate() {
        if (Objects.nonNull(template))
            return template;
        InputStream resourceAsStream = PatientsWriter.class.getClassLoader().getResourceAsStream("template/屈光不正登记表.xlsx");
        try {
            Objects.requireNonNull(resourceAsStream);
            Workbook workbook = WorkbookFactory.create(resourceAsStream);
            template = workbook.getSheetAt(0);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return template;
    }

    @Override
    public void write(Collection<RefractionPatient> data, Sheet targetSheet, Workbook targetWorkbook) {
        Objects.requireNonNull(data);
        Objects.requireNonNull(targetSheet);
        Objects.requireNonNull(targetWorkbook);

        Sheet originSheet = getTemplate();
        ExcelUtil.copySheet(originSheet, targetSheet, targetWorkbook);
        RefractionPatient first = data.iterator().next();
        writeTitle(targetSheet, first.getInspectTime().getYear(), first.getSchoolName());

        CellStyle upCellStyle = targetWorkbook.createCellStyle();
        upCellStyle.setBorderTop(BorderStyle.THIN);
        upCellStyle.setBorderLeft(BorderStyle.THIN);
        upCellStyle.setBorderRight(BorderStyle.THIN);

        CellStyle downCellStyle = targetWorkbook.createCellStyle();
        downCellStyle.setBorderBottom(BorderStyle.THIN);
        downCellStyle.setBorderLeft(BorderStyle.THIN);
        downCellStyle.setBorderRight(BorderStyle.THIN);

        CellStyle aCellStyle = targetWorkbook.createCellStyle();
        aCellStyle.setBorderBottom(BorderStyle.THIN);
        aCellStyle.setBorderLeft(BorderStyle.THIN);
        aCellStyle.setBorderRight(BorderStyle.THIN);
        aCellStyle.setBorderTop(BorderStyle.THIN);

        data = data.stream().sorted((a, b) -> -HosipitalUtil.compareClassName(a.getClassName(), b.getClassName())).toList();
        int line = 3;
        for (RefractionPatient p : data) {
            Row upRow = targetSheet.createRow(line);
            Row downRow = targetSheet.createRow(line + 1);
            writeDatumInRow(upRow, downRow, p, targetSheet, upCellStyle, downCellStyle, aCellStyle);
            line += 2;
        }
    }

    private void writeTitle(Sheet target, Integer year, String schoolName) {
        Cell titleCell = target.getRow(0).getCell(3);
        titleCell.setCellValue(String.format(titleCell.getStringCellValue(), year, schoolName));
    }

    private void writeDatumInRow(Row upRow, Row downRow, RefractionPatient refractionPatient, Sheet sheet, CellStyle upCellStyle, CellStyle downCellStyle, CellStyle aCellStyle) {
        for (int i = 0; i <= 13; i++) {
            downRow.createCell(i).setCellStyle(downCellStyle);
            upRow.createCell(i).setCellStyle(upCellStyle);
        }
        for (int i = 19; i <= 21; i++) {
            downRow.createCell(i).setCellStyle(downCellStyle);
            upRow.createCell(i).setCellStyle(upCellStyle);
        }
        for (int i = 14; i <= 18; i++) {
            downRow.createCell(i).setCellStyle(aCellStyle);
            upRow.createCell(i).setCellStyle(aCellStyle);
        }

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 0, 0));
        upRow.getCell(0).setCellValue(DateUtil.formatDate(refractionPatient.getInspectTime().toDate()));

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 1, 1));

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 2, 2));
        upRow.getCell(2).setCellValue(HosipitalUtil.ageToString(refractionPatient.getAgeMonth()));

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 3, 3));
        upRow.getCell(3).setCellValue(refractionPatient.getClassName());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 4, 4));
        upRow.getCell(4).setCellValue(refractionPatient.getName());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 5, 5));
        upRow.getCell(5).setCellValue(refractionPatient.getGender().toString());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 6, 6));
        upRow.getCell(6).setCellValue(refractionPatient.getNationality());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 7, 7));
        upRow.getCell(7).setCellValue(refractionPatient.getIdentity());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 8, 8));
        upRow.getCell(8).setCellValue(refractionPatient.getDomicile());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 9, 9));
        upRow.getCell(9).setCellValue(refractionPatient.getHomeAddress());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 10, 10));
        upRow.getCell(10).setCellValue(refractionPatient.getFatherName());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 11, 11));
        upRow.getCell(11).setCellValue(refractionPatient.getMotherName());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 12, 12));
        upRow.getCell(12).setCellValue(refractionPatient.getPhone());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 13, 13));
        if (Objects.nonNull(refractionPatient.getRegistration()))
            upRow.getCell(13).setCellValue(refractionPatient.getRegistration().toString());


        downRow.getCell(14).setCellValue("L");
        upRow.getCell(14).setCellValue("R");

        if (Objects.nonNull(refractionPatient.getNakedEyeVisionL()))
            downRow.getCell(15).setCellValue(String.format("%.1f", refractionPatient.getNakedEyeVisionL()));
        if (Objects.nonNull(refractionPatient.getNakedEyeVisionR()))
            upRow.getCell(15).setCellValue(String.format("%.1f", refractionPatient.getNakedEyeVisionR()));

        if (Objects.nonNull(refractionPatient.getSphL()))
            downRow.getCell(16).setCellValue(String.format("%+.2f", refractionPatient.getSphL()));
        if (Objects.nonNull(refractionPatient.getSphR()))
            upRow.getCell(16).setCellValue(String.format("%+.2f", refractionPatient.getSphR()));

        if (Objects.nonNull(refractionPatient.getCylL()))
            downRow.getCell(17).setCellValue(String.format("%.2f", refractionPatient.getCylL()));
        if (Objects.nonNull(refractionPatient.getCylR()))
            upRow.getCell(17).setCellValue(String.format("%.2f", refractionPatient.getCylR()));

        if (Objects.nonNull(refractionPatient.getAxisL()))
            downRow.getCell(18).setCellValue(refractionPatient.getAxisL());
        if (Objects.nonNull(refractionPatient.getAxisR()))
            upRow.getCell(18).setCellValue(refractionPatient.getAxisR());

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 19, 19));
        if (Objects.nonNull(refractionPatient.getEyesight()))
            upRow.getCell(19).setCellValue(String.join(", ", refractionPatient.getEyesight()));

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 20, 20));
        if (Objects.nonNull(refractionPatient.getRefraction()))
            upRow.getCell(20).setCellValue(String.join(", ", refractionPatient.getRefraction()));

        sheet.addMergedRegionUnsafe(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 21, 21));
        if (Objects.nonNull(refractionPatient.getOther()))
            upRow.getCell(21).setCellValue(String.join(", ", refractionPatient.getOther()));

    }
}
