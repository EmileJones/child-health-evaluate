package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.CellRangeAddress;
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

public class RefractionWriter implements SheetWriter {
    private static Sheet template;

    private static Sheet getTemplate() {
        if (Objects.nonNull(template))
            return template;
        InputStream resourceAsStream = PatientWriter.class.getClassLoader().getResourceAsStream("template/屈光不正登记表.xlsx");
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
        for (int i = 0, j = 0; i < data.size(); i += 2, j++) {
            Row upRow = targetSheet.createRow(i + 3);
            Row downRow = targetSheet.createRow(i + 4);
            writeDatumInRow(upRow, downRow, data.get(j), targetSheet);
        }
    }

    private void writeTitle(Sheet target, Integer year, String schoolName) {
        target.getRow(0).getCell(3).setCellValue(year + "年" + schoolName + "幼儿园儿童屈光不正登记表");
    }

    private void writeDatumInRow(Row upRow, Row downRow, ChildInformation childInformation, Sheet sheet) {
        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 0, 0));
        upRow.createCell(0).setCellValue(DateUtil.format(childInformation.getInspectInfos().get(0).getInspectTime()));

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 1, 1));

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 2, 2));
        upRow.createCell(2).setCellValue(DatumConverter.ageToString(childInformation.getInspectInfos().get(0).getAgeMonth()));

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 3, 3));
        upRow.createCell(3).setCellValue(childInformation.getInspectInfos().get(0).getClassName());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 4, 4));
        upRow.createCell(4).setCellValue(childInformation.getName());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 5, 5));
        upRow.createCell(5).setCellValue(childInformation.getGender());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 6, 6));
        upRow.createCell(6).setCellValue(childInformation.getNationality());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 7, 7));
        upRow.createCell(7).setCellValue(childInformation.getIdentity());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 8, 8));
        upRow.createCell(8).setCellValue(childInformation.getDomicile());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 9, 9));
        upRow.createCell(9).setCellValue(childInformation.getHomeAddress());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 10, 10));
        upRow.createCell(10).setCellValue(childInformation.getFatherName());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 11, 11));
        upRow.createCell(11).setCellValue(childInformation.getMotherName());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 12, 12));
        upRow.createCell(12).setCellValue(childInformation.getPhone());

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 13, 13));
        if (Objects.nonNull(childInformation.getRegistration()))
            upRow.createCell(13).setCellValue(childInformation.getRegistration() + "");


        upRow.createCell(14).setCellValue("L");
        downRow.createCell(14).setCellValue("R");

        InspectInformation inspectInformation = childInformation.getInspectInfos().get(0);
        if (Objects.nonNull(inspectInformation.getNakedEyeVisionL()))
            upRow.createCell(15).setCellValue(inspectInformation.getNakedEyeVisionL());
        if (Objects.nonNull(inspectInformation.getNakedEyeVisionR()))
            downRow.createCell(15).setCellValue(inspectInformation.getNakedEyeVisionR());

        if (Objects.nonNull(inspectInformation.getSphL()))
            upRow.createCell(16).setCellValue(inspectInformation.getSphL());
        if (Objects.nonNull(inspectInformation.getSphR()))
            downRow.createCell(16).setCellValue(inspectInformation.getSphR());

        if (Objects.nonNull(inspectInformation.getCylL()))
            upRow.createCell(17).setCellValue(inspectInformation.getCylL());
        if (Objects.nonNull(inspectInformation.getCylR()))
            downRow.createCell(17).setCellValue(inspectInformation.getCylR());

        if (Objects.nonNull(inspectInformation.getAxisL()))
            upRow.createCell(18).setCellValue(inspectInformation.getAxisL());
        if (Objects.nonNull(inspectInformation.getAxisR()))
            downRow.createCell(18).setCellValue(inspectInformation.getAxisR());

        AssessResult assessResult = inspectInformation.getAssessResult();

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 19, 19));
        if (Objects.nonNull(assessResult.getEyesight()))
            upRow.createCell(19).setCellValue(String.join(", ", assessResult.getEyesight()));

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 20, 20));
        if (Objects.nonNull(assessResult.getRefraction()))
            upRow.createCell(20).setCellValue(String.join(", ", assessResult.getEyesight()));

        sheet.addMergedRegion(new CellRangeAddress(upRow.getRowNum(), downRow.getRowNum(), 21, 21));
        if (Objects.nonNull(inspectInformation.getOther()))
            upRow.createCell(21).setCellValue(String.join(", ", inspectInformation.getOther()));
    }
}
