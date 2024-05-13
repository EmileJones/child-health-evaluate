package personal.sun.project.hospital.mysqldb;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import personal.sun.project.hospital.entity.table.ChildInformationTable;

import java.util.List;

/**
 * @author sunhongfei
 */
@Mapper
public interface ChildInfoMapper {
    /**
     * 查找儿童个人信息
     *
     * @param condition 筛选条件，非null的属性都为条件
     * @return 符合条件的儿童信息
     */
    List<ChildInformationTable> select(ChildInformationTable condition);

    /**
     * 根据身份证查找儿童个人信息
     *
     * @param childIdentities 身份证列表
     * @return 符合条件的儿童信息
     */
    List<ChildInformationTable> selectByChildIdentities(@Param("childIdentities") List<String> childIdentities);

    /**
     * 根据id查找儿童个人信息
     *
     * @param childIds id列表
     * @return 符合条件的儿童信息
     */
    List<ChildInformationTable> selectByChildIds(@Param("childIds") List<Long> childIds);

    /**
     * 插入儿童的个人信息
     *
     * @param children 数据
     * @return 插入的个数
     */
    int insert(@Param("children") List<ChildInformationTable> children);

    /**
     * 修改儿童个人信息数据
     *
     * @param child 需要修改的数据，非null为需要修改的数据，根据id修改，id不能为null
     * @return 修改的数据条数
     */
    int update(ChildInformationTable child);
}
