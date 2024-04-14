package personal.sun.project.hospital.service;


import personal.sun.project.hospital.entity.inspect.ChildInformation;

import personal.sun.project.hospital.entity.User;

import java.util.Collection;

/**
 * @author 冯洋
 */
public interface IModifyChildInfoService {
    /**
     * 修改学生信息
     * @param child 学生信息
     * @return false or true
     */
    boolean modifyChildInfo(ChildInformation child);

    /**
     * 获取需要修改的学生信息
     * @param name 姓名
     * @param identityCard 身份证
     * @return 学生列表
     */
    Collection<User> getNeedModifyChildInfo(String name, String identityCard);
}
