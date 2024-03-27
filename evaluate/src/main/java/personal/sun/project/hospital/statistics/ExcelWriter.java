package personal.sun.project.hospital.statistics;

import org.apache.poi.ss.usermodel.Workbook;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.statistics.sheetwriter.SheetWriter;
import personal.sun.utils.ExcelUtil;

import java.io.InputStream;
import java.util.*;

/**
 * @author sunhongfei
 */
public class ExcelWriter {
    private Workbook workbook;

    public ExcelWriter(Workbook workbook) {
        this.workbook = Objects.requireNonNull(workbook);
    }

    public InputStream toInputStream() {
        return ExcelUtil.workbookToInputstream(workbook);
    }

    public <T> void register(String sheetName, SheetWriter<T> writer, Collection<T> datum) {
        writer.write(datum, workbook.createSheet(sheetName), workbook);
    }
}
