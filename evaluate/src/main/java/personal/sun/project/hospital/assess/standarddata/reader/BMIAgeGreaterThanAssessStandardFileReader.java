package personal.sun.project.hospital.assess.standarddata.reader;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.assess.standarddata.IStandardFileReader;
import personal.sun.project.hospital.utils.DatumConverter;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class BMIAgeGreaterThanAssessStandardFileReader implements IStandardFileReader {
    @Override
    public Map<Integer, List<Float>> read(Sheet sheet) {
        Map<Integer, List<Float>> heightHashMap = new HashMap<>();
        List<Float> mutableList = null;
        for (Row row : sheet) {
            for (Cell cell : row) {
                cell.setCellType(CellType.STRING);
            }
        }
        for (int i = 2; i < 30; i++) {
            Row row = sheet.getRow(i);
            List<Float> sdFloats = List.of(Float.parseFloat(row.getCell(1).getStringCellValue()),
                    Float.parseFloat(row.getCell(2).getStringCellValue()),
                    Float.parseFloat(row.getCell(3).getStringCellValue()),
                    Float.parseFloat(row.getCell(4).getStringCellValue()),
                    Float.parseFloat(row.getCell(5).getStringCellValue()),
                    Float.parseFloat(row.getCell(6).getStringCellValue()),
                    Float.parseFloat(row.getCell(7).getStringCellValue()));
            heightHashMap.put(DatumConverter.stringToAgeFemaleBMI(row.getCell(0).getStringCellValue()), sdFloats);
            mutableList = new LinkedList<>(sdFloats);
            mutableList.clear();
            if (i <= 17) {
                sdFloats = List.of(Float.parseFloat(row.getCell(10).getStringCellValue()),
                        Float.parseFloat(row.getCell(11).getStringCellValue()),
                        Float.parseFloat(row.getCell(12).getStringCellValue()),
                        Float.parseFloat(row.getCell(13).getStringCellValue()),
                        Float.parseFloat(row.getCell(14).getStringCellValue()),
                        Float.parseFloat(row.getCell(15).getStringCellValue()),
                        Float.parseFloat(row.getCell(16).getStringCellValue()));
                heightHashMap.put(DatumConverter.stringToAgeFemaleBMI(row.getCell(9).getStringCellValue()), sdFloats);
            }
        }
        return heightHashMap;
    }

}
