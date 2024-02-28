package personal.sun.project.hospital.statistics;

import org.apache.poi.ss.usermodel.Workbook;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hosptial.utils.ExcelUtil;

import java.io.InputStream;
import java.util.*;

/**
 * @author sunhongfei
 */
public class ExcelWriter {
    private Map<String, SheetWriter> writers;
    private Map<String, List<ChildInformation>> data;
    private Workbook workbook;

    public ExcelWriter(Workbook workbook) {
        this.writers = new HashMap<>();
        this.data = new HashMap<>();
        this.workbook = Objects.requireNonNull(workbook);
    }

    public InputStream convertToExcel() {
        writers.forEach((key, value) -> {
            SheetWriter sheetWriter = writers.get(key);
            sheetWriter.write(data.get(key), workbook.createSheet(key), workbook);
        });
        return ExcelUtil.workbookToInputstream(workbook);
    }

    public void register(String sheetName, SheetWriter writer, List<ChildInformation> datum) {
        writers.put(sheetName, Objects.requireNonNull(writer));
        data.put(sheetName, Objects.requireNonNull(datum));
    }
}
