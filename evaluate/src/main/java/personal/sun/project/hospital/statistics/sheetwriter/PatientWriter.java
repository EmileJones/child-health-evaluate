package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import personal.sun.project.hospital.entity.AssessResult;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.statistics.SheetWriter;
import personal.sun.project.hospital.utils.DatumConverter;
import personal.sun.project.hosptial.utils.DateUtil;
import personal.sun.project.hosptial.utils.ExcelUtil;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

public class PatientWriter implements SheetWriter {
    private static Sheet template;

    private static Sheet getTemplate() {
        if (Objects.nonNull(template))
            return template;
        InputStream resourceAsStream = PatientWriter.class.getClassLoader().getResourceAsStream("template/患病登记表.xlsx");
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
    public void write(List<ChildInformation> data, Sheet targetSheet, Workbook targetWorkbook) {
        Objects.requireNonNull(data);
        Objects.requireNonNull(targetSheet);
        Objects.requireNonNull(targetWorkbook);

        Sheet originSheet = getTemplate();
        ExcelUtil.copySheet(originSheet, targetSheet, targetWorkbook);
        writeTitle(targetSheet, DateUtil.getYear(data.get(0).getInspectInfos().get(0).getInspectTime()), data.get(0).getInspectInfos().get(0).getSchoolName());
        for (int i = 0; i < data.size(); i++) {
            Row row = targetSheet.createRow(i + 3);
            writeDatumInRow(row, data.get(i));
        }
    }

    private void writeTitle(Sheet target, Integer year, String schoolName) {
        target.getRow(0).getCell(3).setCellValue(year + "年" + schoolName + "幼儿园儿童患病登记表");
    }

    private void writeDatumInRow(Row row, ChildInformation childInformation) {
        InspectInformation inspectInformation = childInformation.getInspectInfos().get(0);
        AssessResult assessResult = inspectInformation.getAssessResult();
        row.createCell(0).setCellValue(DateUtil.format(inspectInformation.getInspectTime()));
        row.createCell(2).setCellValue(DatumConverter.ageToString(inspectInformation.getAgeMonth()));
        row.createCell(3).setCellValue(inspectInformation.getClassName());
        row.createCell(4).setCellValue(childInformation.getName());
        row.createCell(5).setCellValue(childInformation.getGender());
        row.createCell(6).setCellValue(childInformation.getNationality());
        row.createCell(7).setCellValue(childInformation.getIdentity());
        row.createCell(8).setCellValue(childInformation.getDomicile());
        row.createCell(9).setCellValue(childInformation.getHomeAddress());
        row.createCell(10).setCellValue(childInformation.getFatherName());
        row.createCell(11).setCellValue(childInformation.getMotherName());
        row.createCell(12).setCellValue(childInformation.getPhone());
        if (Objects.nonNull(childInformation.getRegistration()))
            row.createCell(13).setCellValue(childInformation.getRegistration() + "");
        if (Objects.nonNull(inspectInformation.getHeight()))
            row.createCell(14).setCellValue(inspectInformation.getHeight());
        if (Objects.nonNull(inspectInformation.getWeight()))
            row.createCell(15).setCellValue(inspectInformation.getWeight());
        if (Objects.nonNull(inspectInformation.getToothNum()))
            row.createCell(16).setCellValue(inspectInformation.getToothNum());
        if (Objects.nonNull(inspectInformation.getDecayedToothNum()))
            row.createCell(17).setCellValue(inspectInformation.getDecayedToothNum());
        if (Objects.nonNull(inspectInformation.getOralIlls()))
            row.createCell(18).setCellValue(String.join(", ", inspectInformation.getOralIlls()));
        if (Objects.nonNull(inspectInformation.getSpirit()))
            row.createCell(19).setCellValue(String.join(", ", inspectInformation.getSpirit()));
        if (Objects.nonNull(inspectInformation.getHb()))
            row.createCell(20).setCellValue(inspectInformation.getHb());
        if (Objects.nonNull(assessResult.getAgeHeight()))
            row.createCell(21).setCellValue(assessResult.getAgeHeight());
        if (Objects.nonNull(assessResult.getAgeHeight()))
            row.createCell(22).setCellValue(assessResult.getAgeWeight());
        if (Objects.nonNull(assessResult.getHeightWeight()))
            row.createCell(23).setCellValue(assessResult.getHeightWeight());
        if (Objects.nonNull(assessResult.getHb()))
            row.createCell(24).setCellValue(assessResult.getHb());
        if (Objects.nonNull(inspectInformation.getOther()))
            row.createCell(25).setCellValue(String.join(", ", inspectInformation.getOther()));
    }
}
