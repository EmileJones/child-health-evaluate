package personal.sun.project.hospital.mysqldb;


import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import personal.sun.project.hospital.mysqldb.entity.InspectInfo;

import java.util.List;

/**
 * @author sunhongfei
 */
@Mapper
public interface InspectInfoMapper {
    /**
     * 根据条件查找体检信息
     *
     * @param condition 筛选条件，非null的属性都为条件
     * @return 符合条件的体检信息
     */
    List<InspectInfo> select(InspectInfo condition);

    /**
     * 根据childId查找体检信息
     *
     * @param childrenId 根据儿童的id列表查询
     * @return 在列表中的所有儿童的体检信息
     */
    List<InspectInfo> selectByChildrenId(@Param("childrenId") List<Long> childrenId);

    /**
     * 根据体检时间和身份证号查找信息查找体检信息
     *
     * @param conditions 根据儿童的体检时间和身份证列表查询，只需要inspectTime和identity字段 <br/>
     *                   inspectTime 指明了查询儿童体检信息的年份，只要在当年有数据就会返回，尽管那条数据可能和指明的时间不符合
     * @return 在列表中的所有儿童的体检信息
     */
    List<InspectInfo> selectByChildIdentityAndInspectTime(@Param("conditions") List<InspectInfo> conditions);

    /**
     * 插入体检信息
     *
     * @param infos 数据
     * @return 插入的个数
     */
    int insert(@Param("infos") List<InspectInfo> infos);

    /**
     * 修改体检信息
     *
     * @param info 需要修改的数据，非null为需要修改的数据，根据id修改，id不能为null <br/>
     *             如果other为null且inspectTime不为null，则将other设置为null，这是为了兼容未参加体检的儿童信息的修改
     * @return 修改的数据条数
     */
    int update(InspectInfo info);

    /**
     * 查找当年的所有体检数据
     *
     * @param year 需要查询的年份
     * @return 所有体检数据
     */
    List<InspectInfo> selectInspectInfoByYear(@Param("year") int year, @Param("userId") long userId);
}
