package personal.sun.project.hospital.service;

import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.enumeration.InspectType;

import java.util.List;

/**
 * @author 冯洋
 */
public interface IAssessService {
    /**
     * 评估
     *
     * @param childInfoList 儿童体检数据
     * @return
     */
    List<ChildInformation> assessChildren(List<ChildInformation> childInfoList, InspectType type, Long userId);
}
