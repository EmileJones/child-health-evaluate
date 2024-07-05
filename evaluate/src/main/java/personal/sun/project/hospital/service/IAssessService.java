package personal.sun.project.hospital.service;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.vo.BasicPhysicalAssessResult;
import personal.sun.project.hospital.entity.vo.BasicPhysicalInfo;

import java.util.List;

/**
 * @author 冯洋
 */
public interface IAssessService {
    /**
     * 评估儿童的所有数据，儿童的某一项体检数据可以为null
     *
     * @param childInfoList 儿童所有体检数据
     */
    List<ChildInformation> assessChildren(List<ChildInformation> childInfoList, Long userId);

    /**
     * 评估儿童的基本身体数据，经常用来评价入托儿童的身体情况
     *
     * @param basicPhysicalInfo 儿童基本体检数据
     */
    BasicPhysicalAssessResult assessBasicPhysicalStatus(BasicPhysicalInfo basicPhysicalInfo);
}
