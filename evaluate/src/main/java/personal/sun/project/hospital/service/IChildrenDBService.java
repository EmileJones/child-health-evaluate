package personal.sun.project.hospital.service;

import personal.sun.project.hospital.entity.ChildInformation;

import java.util.Date;
import java.util.List;

/**
 * @author sunhongfei
 */
public interface IChildrenDBService {
    /**
     * 根据身份证获取所有的儿童体检数据
     *
     * @param identityList 身份证列表
     * @param userId 用户id
     * @return 身份证在列表中的儿童体检信息
     */
    List<ChildInformation> getAllDataOfChildrenByIdentity(List<String> identityList, Integer userId);

    /**
     * 根据姓名获取所有的儿童体检数据
     *
     * @param name 姓名
     * @param userId   用户id
     * @return 名称符合条件的儿童
     */
    List<ChildInformation> getAllDataOfChildrenByName(String name, Integer userId);

    /**
     * 通过年份获取所有儿童体检数据
     *
     * @param year   年份（只读取年，多余的时间省去）
     * @param userId 用户id
     * @return 所有当年体检的儿童体检信息
     */
    List<ChildInformation> getAllDataOfChildrenByYear(int year, Integer userId);

    /**
     * 根据id，更新儿童数据
     *
     * @param childInfo 需要更改的儿童数据（非null数据为需要修改的数据）
     * @return 是否更改成功
     */
    void updateChild(ChildInformation childInfo);

    /**
     * 增加儿童体检数据，如果数据库已存在数据，那么旧的数据不会被更新
     *
     * @param childrenList 儿童体检数据
     * @param userId       用户id
     * @return 是否增加成功
     */
    void insertChildren(List<ChildInformation> childrenList, Integer userId);
}
