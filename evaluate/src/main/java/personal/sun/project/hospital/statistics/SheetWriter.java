package personal.sun.project.hospital.statistics;

import org.apache.poi.ss.usermodel.Sheet;
import personal.sun.project.hospital.entity.ChildInformation;

import java.util.List;
import java.util.Map;

/**
 * @author sunhongfei
 */
public interface SheetWriter {
    /**
     * 将需要的统计数据提取出来，并按照格式写入sheet中
     * @param data 全部统计数据
     * @param sheet sheet对象
     */
    void write(Map<String, List<ChildInformation>> data, Sheet sheet);
}
