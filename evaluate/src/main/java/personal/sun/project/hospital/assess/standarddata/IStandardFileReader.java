package personal.sun.project.hospital.assess.standarddata;

import org.apache.poi.ss.usermodel.Sheet;

/**
 * @author sunhongfei
 */
public interface IStandardFileReader {
    /**
     * 通过sheet文件将数据读出并存入map中
     *
     * @param sheet 需要读取的sheet
     * @return 用来存储结果的map
     */
    Object read(Sheet sheet);
}
