package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.*;
import personal.sun.project.hospital.entity.patient.Patient;
import personal.sun.project.hospital.utils.HosipitalUtil;
import personal.sun.utils.DateUtil;
import personal.sun.utils.ExcelUtil;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class PatientsWriter implements SheetWriter<Patient> {
    private static Sheet template;
    private static Map<String, Integer> mapClassNameToInt;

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

    private static Map<String, Integer> getMapClassNameToInt() {
        if (Objects.nonNull(mapClassNameToInt))
            return mapClassNameToInt;
        mapClassNameToInt = new HashMap<>();
        InputStream classSortRule = PatientsWriter.class.getClassLoader().getResourceAsStream("ClassSortRule");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(classSortRule));
        List<String> lines = bufferedReader.lines().collect(Collectors.toList());
        int nowValue = lines.size();
        for (String line : lines)
            mapClassNameToInt.put(line, nowValue--);
        return mapClassNameToInt;
    }

    @Override
    public void write(Collection<Patient> data, Sheet targetSheet, Workbook targetWorkbook) {
        Objects.requireNonNull(data);
        Objects.requireNonNull(targetSheet);
        Objects.requireNonNull(targetWorkbook);


        Sheet originSheet = getTemplate();
        ExcelUtil.copySheet(originSheet, targetSheet, targetWorkbook);
        Patient first = data.iterator().next();
        writeTitle(targetSheet, first.getInspectTime().getYear(), first.getSchoolName());

        CellStyle cellStyle = targetWorkbook.createCellStyle();
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);

        data = sortByClassName(data);
        int line = 3;
        for (Patient p : data) {
            Row row = targetSheet.createRow(line);
            writeDatumInRow(row, p, cellStyle);
            line++;
        }
    }

    private void writeTitle(Sheet target, Integer year, String schoolName) {
        Cell titleCell = target.getRow(0).getCell(3);
        titleCell.setCellValue(String.format(titleCell.getStringCellValue(), year, schoolName));
    }

    private Collection<Patient> sortByClassName(Collection<Patient> data) {
        return data.stream().sorted((a, b) -> {
            String aClassName = a.getClassName();
            String bClassName = b.getClassName();
            int aValue = getMapClassNameToInt().getOrDefault(aClassName, 0);
            int bValue = getMapClassNameToInt().getOrDefault(bClassName, 0);
            int compare = 0;
            if (aValue == 0 && bValue == 0)
                compare = aClassName.compareTo(bClassName);
            compare = aValue - bValue;
            compare = -compare;
            return compare;
        }).collect(Collectors.toList());
    }

    private void writeDatumInRow(Row row, Patient patient, CellStyle cellStyle) {
        for (int i = 0; i <= 25; i++)
            row.createCell(i).setCellStyle(cellStyle);
        row.getCell(0).setCellValue(DateUtil.formatDate(patient.getInspectTime().toDate()));
        row.getCell(2).setCellValue(HosipitalUtil.ageToString(patient.getAgeMonth()));
        row.getCell(3).setCellValue(patient.getClassName());
        row.getCell(4).setCellValue(patient.getName());
        row.getCell(5).setCellValue(patient.getGender().toString());
        row.getCell(6).setCellValue(patient.getNationality());
        row.getCell(7).setCellValue(patient.getIdentity());
        row.getCell(8).setCellValue(patient.getDomicile());
        row.getCell(9).setCellValue(patient.getHomeAddress());
        row.getCell(10).setCellValue(patient.getFatherName());
        row.getCell(11).setCellValue(patient.getMotherName());
        row.getCell(12).setCellValue(patient.getPhone());
        if (Objects.nonNull(patient.getRegistration()))
            row.getCell(13).setCellValue(patient.getRegistration().toString());
        if (Objects.nonNull(patient.getHeight()))
            row.getCell(14).setCellValue(String.format("%.1f", patient.getHeight()));
        if (Objects.nonNull(patient.getWeight()))
            row.getCell(15).setCellValue(String.format("%.1f", patient.getWeight()));
        if (Objects.nonNull(patient.getToothNum()))
            row.getCell(16).setCellValue(patient.getToothNum());
        if (Objects.nonNull(patient.getDecayedToothNum()))
            row.getCell(17).setCellValue(patient.getDecayedToothNum());
        if (Objects.nonNull(patient.getOralIlls()))
            row.getCell(18).setCellValue(String.join(", ", patient.getOralIlls()));
        if (Objects.nonNull(patient.getSpirit()))
            row.getCell(19).setCellValue(String.join(", ", patient.getSpirit()));
        if (Objects.nonNull(patient.getHb()))
            row.getCell(20).setCellValue(patient.getHb());
        if (Objects.nonNull(patient.getAgeHeight()))
            row.getCell(21).setCellValue(patient.getAgeHeight());
        if (Objects.nonNull(patient.getAgeHeight()))
            row.getCell(22).setCellValue(patient.getAgeWeight());
        if (Objects.nonNull(patient.getHeightWeight()))
            row.getCell(23).setCellValue(patient.getHeightWeight());
        if (Objects.nonNull(patient.getHbEvaluate()))
            row.getCell(24).setCellValue(patient.getHbEvaluate());
        if (Objects.nonNull(patient.getOther()))
            row.getCell(25).setCellValue(String.join(", ", patient.getOther()));
    }
}
