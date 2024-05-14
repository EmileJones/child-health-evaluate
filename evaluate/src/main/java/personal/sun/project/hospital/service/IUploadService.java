package personal.sun.project.hospital.service;

import personal.sun.project.hospital.entity.inspect.ChildInformation;
import personal.sun.project.hospital.entity.table.UploadStatusTable;

import java.util.List;

public interface IUploadService {
    /**
     * 获取需要录入的儿童信息
     *
     * @param limit  需要上传的个数
     * @param userId 用户id
     * @return 儿童信息，如果没有则返回一个空的数组
     */
    List<ChildInformation> getNeedUploadChildInformation(Integer limit, Long userId);

    /**
     * 获取在上传中发生异常的数据
     *
     * @param offset 偏移
     * @param limit  获取的数据个数
     * @param userId 用户id
     * @return 返回[offset, limit)的数据，如果没有则返回一个空的数组
     */
    List<ChildInformation> getUploadExceptionChildInformation(Integer offset, Integer limit, Long userId);

    /**
     * 获取没有建立档案的儿童数据
     *
     * @param offset 偏移
     * @param limit  获取的数据个数
     * @param userId 用户id
     * @return 返回[offset, limit)的数据，如果没有则返回一个空的数组
     */
    List<ChildInformation> getHaveNotArchiveChildInformation(Integer offset, Integer limit, Long userId);

    /**
     * 更新上传状态，通过inspectId来定位数据
     *
     * @param uploadStatus 需要更新的数据，inspectId不能为null
     * @param userId       用户id
     */
    void updateStatus(List<UploadStatusTable> uploadStatus, Long userId);
}
