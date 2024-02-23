package personal.sun.project.hospital.assess.standarddata.reader;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.assess.standarddata.IStandardFileReader;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class BMIAssessStandardFileReader implements IStandardFileReader {
    @Override
    public Object read(Sheet sheet) {
        Map<Float, List<Float>> heightHashMap = new HashMap<>();
        List<Float> mutableList = null;
        for (Row row : sheet) {
            for (Cell cell : row) {
                cell.setCellType(CellType.STRING);
            }
        }

        for (int i = 3; i < 32; i++) {
            Row row = sheet.getRow(i);
            List<Float> heightFloats = new LinkedList<>();
            heightFloats = List.of(Float.parseFloat(row.getCell(1).getStringCellValue()),
                    Float.parseFloat(row.getCell(2).getStringCellValue()),
                    Float.parseFloat(row.getCell(3).getStringCellValue()),
                    Float.parseFloat(row.getCell(4).getStringCellValue()),
                    Float.parseFloat(row.getCell(5).getStringCellValue()),
                    Float.parseFloat(row.getCell(6).getStringCellValue()),
                    Float.parseFloat(row.getCell(7).getStringCellValue()));
            heightHashMap.put(Float.parseFloat(row.getCell(0).getStringCellValue()), heightFloats);
            mutableList = new LinkedList<>(heightFloats);
            mutableList.clear();
            heightFloats = List.of(Float.parseFloat(row.getCell(10).getStringCellValue()),
                    Float.parseFloat(row.getCell(11).getStringCellValue()),
                    Float.parseFloat(row.getCell(12).getStringCellValue()),
                    Float.parseFloat(row.getCell(13).getStringCellValue()),
                    Float.parseFloat(row.getCell(14).getStringCellValue()),
                    Float.parseFloat(row.getCell(15).getStringCellValue()),
                    Float.parseFloat(row.getCell(16).getStringCellValue()));
            heightHashMap.put(Float.parseFloat(row.getCell(9).getStringCellValue()), heightFloats);
            mutableList = new LinkedList<>(heightFloats);
            mutableList.clear();

            if(i != 31) {
                heightFloats = List.of(Float.parseFloat(row.getCell(19).getStringCellValue()),
                        Float.parseFloat(row.getCell(20).getStringCellValue()),
                        Float.parseFloat(row.getCell(21).getStringCellValue()),
                        Float.parseFloat(row.getCell(22).getStringCellValue()),
                        Float.parseFloat(row.getCell(23).getStringCellValue()),
                        Float.parseFloat(row.getCell(24).getStringCellValue()),
                        Float.parseFloat(row.getCell(25).getStringCellValue()));
                heightHashMap.put(Float.parseFloat(row.getCell(18).getStringCellValue()), heightFloats);
            }
        }
        return heightHashMap;
    }

}
