package personal.sun.project.hospital.assess.standarddata.reader;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.assess.standarddata.IStandardFileReader;
import personal.sun.project.hospital.utils.DatumConverter;

import java.util.*;

public class HeightAssessStandardFileReader implements IStandardFileReader {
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
            List<Float> heightFloats;
            String value = row.getCell(0).getStringCellValue();
            if (!value.isEmpty())
                year = value;
            mouth = row.getCell(1).getStringCellValue();
            heightFloats = Arrays.asList(Float.parseFloat(row.getCell(2).getStringCellValue()),
                    Float.parseFloat(row.getCell(3).getStringCellValue()),
                    Float.parseFloat(row.getCell(4).getStringCellValue()),
                    Float.parseFloat(row.getCell(5).getStringCellValue()),
                    Float.parseFloat(row.getCell(6).getStringCellValue()),
                    Float.parseFloat(row.getCell(7).getStringCellValue()),
                    Float.parseFloat(row.getCell(8).getStringCellValue()));
            heightHashMap.put(DatumConverter.getMouth(year, mouth), heightFloats);
        }
        return heightHashMap;
    }

}
