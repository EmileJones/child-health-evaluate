package personal.sun.project.hospital.service;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.UploadStatusTable;

import java.util.List;

/**
 * @author sunhongfei
 */
public interface IChildrenDBService {
    /**
     * 根据身份证获取所有的儿童体检数据，不包含上传状态
     *
     * @param identityList 身份证列表
     * @param userId       用户id
     * @return 身份证在列表中的儿童体检信息
     */
    List<ChildInformation> getAllDataOfChildrenByIdentity(List<String> identityList, Long userId);

    /**
     * 根据姓名获取所有的儿童体检数据，不包含上传状态
     *
     * @param name   姓名
     * @param userId 用户id
     * @return 名称符合条件的儿童
     */
    List<ChildInformation> getAllDataOfChildrenByName(String name, Long userId);

    /**
     * 通过年份获取所有儿童体检数据，不包含上传状态
     *
     * @param year   年份（只读取年，多余的时间省去）
     * @param userId 用户id
     * @return 所有当年体检的儿童体检信息
     */
    List<ChildInformation> getAllDataOfChildrenByYear(int year, Long userId);

    /**
     * 根据id，更新儿童数据
     *
     * @param childInfo 需要更改的儿童数据（非null数据为需要修改的数据）
     */
    void updateChild(ChildInformation childInfo);

    /**
     * 根据inspectId修改状态
     *
     * @param uploadStatusTableList 需要更改的内容
     * @param userId                用户id
     */
    void updateUploadStatus(List<UploadStatusTable> uploadStatusTableList, Long userId);

    /**
     * 通过 inspectId 查找更新状态
     *
     * @param inspectIds id列表
     * @param userId     用户id
     * @return UploadStatusTable 列表
     */
    List<UploadStatusTable> selectUploadStatusByInspectId(List<Long> inspectIds, Long userId);

    /**
     * 增加儿童体检数据，如果数据库已存在数据，那么旧的数据不会被更新
     *
     * @param childrenList 儿童体检数据
     * @param userId       用户id
     */
    void insertChildren(List<ChildInformation> childrenList, Long userId);

    /**
     * 根据录入条件查找符合查询条件的所有儿童信息
     * @param condition  查询条件
     * @param userId 用户id
     * @return 查询结果
     */
    List<ChildInformation> selectChildrenInformationByUploadStatus(UploadStatusTable condition, Long userId);
}
