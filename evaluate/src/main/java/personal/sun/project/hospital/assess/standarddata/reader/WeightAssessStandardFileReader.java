package personal.sun.project.hospital.assess.standarddata.reader;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.assess.standarddata.IStandardFileReader;
import personal.sun.project.hospital.utils.DatumConverter;

import java.util.*;

public class WeightAssessStandardFileReader implements IStandardFileReader {
    @Override
    public Object read(Sheet sheet) {
        Map<Integer, List<Float>> heightHashMap = new HashMap<>();

        for (Row row : sheet) {
            for (Cell cell : row) {
                cell.setCellType(CellType.STRING);
            }
        }
        String year = null;
        String mouth = null;
        for (int i = 3; i < sheet.getLastRowNum(); i++) {
            Row row = sheet.getRow(i);
            List<Float> heightFloats = new ArrayList<>();
            String value = row.getCell(0).getStringCellValue();
            if (!value.isEmpty()) year = value;
            mouth = row.getCell(1).getStringCellValue();

            heightFloats = Arrays.asList(Float.parseFloat(row.getCell(9).getStringCellValue()),
                    Float.parseFloat(row.getCell(10).getStringCellValue()),
                    Float.parseFloat(row.getCell(11).getStringCellValue()),
                    Float.parseFloat(row.getCell(12).getStringCellValue()),
                    Float.parseFloat(row.getCell(13).getStringCellValue()),
                    Float.parseFloat(row.getCell(14).getStringCellValue()),
                    Float.parseFloat(row.getCell(15).getStringCellValue()));
            heightHashMap.put(DatumConverter.getMouth(year, mouth), heightFloats);
        }
        return heightHashMap;
    }
}
