package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.entity.patient.Patient;
import personal.sun.project.hospital.utils.HosipitalUtil;
import personal.sun.utils.DateUtil;
import personal.sun.utils.ExcelUtil;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Objects;

public class PatientsWriter implements SheetWriter<Patient> {
    private static Sheet template;

    private static Sheet getTemplate() {
        if (Objects.nonNull(template))
            return template;
        InputStream resourceAsStream = PatientsWriter.class.getClassLoader().getResourceAsStream("template/患病登记表.xlsx");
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
    public void write(Collection<Patient> data, Sheet targetSheet, Workbook targetWorkbook) {
        Objects.requireNonNull(data);
        Objects.requireNonNull(targetSheet);
        Objects.requireNonNull(targetWorkbook);

        Sheet originSheet = getTemplate();
        ExcelUtil.copySheet(originSheet, targetSheet, targetWorkbook);
        Patient first = data.iterator().next();
        writeTitle(targetSheet, DateUtil.getYear(first.getInspectTime()), first.getSchoolName());
        int line = 3;
        for (Patient p : data) {
            Row row = targetSheet.createRow(line);
            writeDatumInRow(row, p);
            line++;
        }
    }

    private void writeTitle(Sheet target, Integer year, String schoolName) {
        Cell titleCell = target.getRow(0).getCell(3);
        titleCell.setCellValue(String.format(titleCell.getStringCellValue(), year, schoolName));
    }

    private void writeDatumInRow(Row row, Patient patient) {
        row.createCell(0).setCellValue(DateUtil.formatDate(patient.getInspectTime()));
        row.createCell(2).setCellValue(HosipitalUtil.ageToString(patient.getAgeMonth()));
        row.createCell(3).setCellValue(patient.getClassName());
        row.createCell(4).setCellValue(patient.getName());
        row.createCell(5).setCellValue(patient.getGender().toString());
        row.createCell(6).setCellValue(patient.getNationality());
        row.createCell(7).setCellValue(patient.getIdentity());
        row.createCell(8).setCellValue(patient.getDomicile());
        row.createCell(9).setCellValue(patient.getHomeAddress());
        row.createCell(10).setCellValue(patient.getFatherName());
        row.createCell(11).setCellValue(patient.getMotherName());
        row.createCell(12).setCellValue(patient.getPhone());
        if (Objects.nonNull(patient.getRegistration()))
            row.createCell(13).setCellValue(patient.getRegistration().toString());
        if (Objects.nonNull(patient.getHeight()))
            row.createCell(14).setCellValue(patient.getHeight());
        if (Objects.nonNull(patient.getWeight()))
            row.createCell(15).setCellValue(patient.getWeight());
        if (Objects.nonNull(patient.getToothNum()))
            row.createCell(16).setCellValue(patient.getToothNum());
        if (Objects.nonNull(patient.getDecayedToothNum()))
            row.createCell(17).setCellValue(patient.getDecayedToothNum());
        if (Objects.nonNull(patient.getOralIlls()))
            row.createCell(18).setCellValue(String.join(", ", patient.getOralIlls()));
        if (Objects.nonNull(patient.getSpirit()))
            row.createCell(19).setCellValue(String.join(", ", patient.getSpirit()));
        if (Objects.nonNull(patient.getHb()))
            row.createCell(20).setCellValue(patient.getHb());
        if (Objects.nonNull(patient.getAgeHeight()))
            row.createCell(21).setCellValue(patient.getAgeHeight());
        if (Objects.nonNull(patient.getAgeHeight()))
            row.createCell(22).setCellValue(patient.getAgeWeight());
        if (Objects.nonNull(patient.getHeightWeight()))
            row.createCell(23).setCellValue(patient.getHeightWeight());
        if (Objects.nonNull(patient.getHbEvaluate()))
            row.createCell(24).setCellValue(patient.getHbEvaluate());
        if (Objects.nonNull(patient.getOther()))
            row.createCell(25).setCellValue(String.join(", ", patient.getOther()));
    }
}
