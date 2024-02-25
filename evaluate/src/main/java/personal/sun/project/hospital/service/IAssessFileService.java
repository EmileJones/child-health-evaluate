package personal.sun.project.hospital.service;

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
    InputStream assessFile(InputStream excelInputStream, InspectType type, Long userId);
}
