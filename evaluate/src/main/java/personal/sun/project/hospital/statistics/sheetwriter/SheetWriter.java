package personal.sun.project.hospital.statistics.sheetwriter;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import personal.sun.project.hospital.entity.ChildInformation;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * @author sunhongfei
 */
public interface SheetWriter<T> {
    /**
     * 将需要的统计数据提取出来，并按照格式写入sheet中
     *
     * @param data           统计数据
     * @param targetSheet    目标sheet对象
     * @param targetWorkbook 目标workbook对象
     */
    void write(Collection<T> data, Sheet targetSheet, Workbook targetWorkbook);
}
