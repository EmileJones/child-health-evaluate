package personal.sun.project.hospital.service;

import org.apache.poi.ss.usermodel.Workbook;
import personal.sun.project.hospital.enumeration.InspectType;

import java.io.InputStream;

/**
 * @author 冯洋
 */
public interface IAssessFileService {
    /**
     * 写入评估结果
     *
     * @param excelInputStream 体检登记表
     * @return
     */
    Workbook assessFile(InputStream excelInputStream, Long userId);
}
