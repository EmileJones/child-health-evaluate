package personal.sun.project.hospital.assess.standarddata.reader;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.assess.standarddata.IStandardFileReader;
import personal.sun.project.hospital.utils.HosipitalUtil;

import java.util.*;

public class HeadCircumferenceAssessStandardFileReader implements IStandardFileReader {
    @Override
    public Object read(Sheet sheet) {
        Map<Integer, List<Float>> headCircumferenceHashMap = new HashMap<>();

        for (Row row : sheet) {
            for (Cell cell : row) {
                cell.setCellType(CellType.STRING);
            }
        }
        String year = null;
        String mouth;
        for (int i = 3; i < sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            // 如果碰到图表就结束
            try {
                Float.parseFloat(row.getCell(22).getStringCellValue());
            } catch (Exception e) {
                break;
            }
            List<Float> headCircumferenceFloats;
            String value = row.getCell(0).getStringCellValue();
            if (!value.isEmpty())
                year = value;
            mouth = row.getCell(1).getStringCellValue();

            headCircumferenceFloats = Arrays.asList(Float.parseFloat(row.getCell(16).getStringCellValue()),
                    Float.parseFloat(row.getCell(17).getStringCellValue()),
                    Float.parseFloat(row.getCell(18).getStringCellValue()),
                    Float.parseFloat(row.getCell(19).getStringCellValue()),
                    Float.parseFloat(row.getCell(20).getStringCellValue()),
                    Float.parseFloat(row.getCell(21).getStringCellValue()),
                    Float.parseFloat(row.getCell(22).getStringCellValue()));
            headCircumferenceHashMap.put(HosipitalUtil.getMouth(year, mouth), headCircumferenceFloats);
        }
        return headCircumferenceHashMap;
    }
}
