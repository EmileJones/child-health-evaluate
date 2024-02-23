package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.entity.AssessResult;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.entity.InspectInformation;
import personal.sun.project.hospital.statistics.SheetWriter;
import personal.sun.project.hospital.utils.DatumConverter;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class PatientWriter implements SheetWriter {
    @Override
    public void write(Map<String, List<ChildInformation>> data, Sheet sheet) {
        List<ChildInformation> patient = data.get("patient");
        Objects.requireNonNull(patient);
        for (int i = 0; i < patient.size(); i++) {
            Row row = sheet.createRow(i + 3);
            writeDatumInRow(row, patient.get(i));
        }
    }

    private void writeDatumInRow(Row row, ChildInformation childInformation) {
        InspectInformation inspectInformation = childInformation.getInspectInfos().get(0);
        AssessResult assessResult = inspectInformation.getAssessResult();
        row.createCell(0).setCellValue(inspectInformation.getInspectTime());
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
        row.createCell(13).setCellValue(childInformation.getRegistration());
        row.createCell(14).setCellValue(inspectInformation.getHeight());
        row.createCell(15).setCellValue(inspectInformation.getWeight());
        row.createCell(16).setCellValue(inspectInformation.getToothNum());
        row.createCell(17).setCellValue(inspectInformation.getDecayedToothNum());
        row.createCell(18).setCellValue(String.join("，", inspectInformation.getOralIlls()));
        row.createCell(19).setCellValue(String.join(",", inspectInformation.getSpirit()));
        row.createCell(20).setCellValue(inspectInformation.getHb());
        row.createCell(21).setCellValue(assessResult.getAgeHeight());
        row.createCell(22).setCellValue(assessResult.getAgeWeight());
        row.createCell(23).setCellValue(assessResult.getHeightWeight());
        row.createCell(24).setCellValue(assessResult.getHb());
        row.createCell(25).setCellValue(String.join(",", inspectInformation.getOther()));
    }
}
