package personal.sun.project.hospital.service;

import org.apache.poi.ss.usermodel.Workbook;

/**
 * @author sunhongfei
 */
public interface IStatisticsFileService {
    /**
     * 获取当年的统计文件
     *
     * @return 统计表文件流
     */
    Workbook getStatisticsFile(int year, Long userId);

    /**
     * 获取当年的患病登记表
     *
     * @return 患病登记表文件流
     */
    Workbook getPatientBill(int year, Long userId);
}
