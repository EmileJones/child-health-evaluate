package personal.sun.project.hospital.mysqldb;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import personal.sun.project.hospital.exception.TestException;
import personal.sun.project.hospital.mysqldb.db.TestDB;
import personal.sun.project.hospital.mysqldb.entity.ChildInfo;

import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ChildInfoMapperTest {
    @Autowired
    private ChildInfoMapper childInfoMapper;
    @Autowired
    private TestDB testDB;

    @Test
    @Order(1)
    public void testInsert() {
        int insert = childInfoMapper.insert(testDB.getChildInfos());
        if (insert != testDB.getChildInfos().size())
            throw new TestException("insert not equals " + testDB.getChildInfos().size());
    }


    @Test
    @Order(2)
    public void testSelect() {
        ChildInfo condition = new ChildInfo();
        condition.setGender('女');
        List<ChildInfo> select = childInfoMapper.select(condition);
        if (!"疯羊".equals(select.get(0).getName()))
            throw new TestException("Can't found female");
    }

    @Test
    @Order(3)
    public void testSelectByIdentities() {
        List<ChildInfo> childInfos = childInfoMapper.selectByChildIdentities(List.of("140423200210270054"));
        System.out.println(childInfos);
        if (!"孙鸿飞".equals(childInfos.get(0).getName()))
            throw new TestException("Can't found '孙鸿飞'");
    }


    @Test
    @Order(4)
    public void testSelectById() {
        List<ChildInfo> childInfos = childInfoMapper.selectByChildIds(List.of(1L));
        if (childInfos.isEmpty())
            throw new TestException("Can't found datum by id");
    }

    @Test
    @Order(5)
    public void testUpdate() {
        ChildInfo childInfo = new ChildInfo();
        childInfo.setId(1L);
        childInfo.setRegistration('非');
        int update = childInfoMapper.update(childInfo);
        if (update != 1)
            throw new TestException("UpdateFailure");
        List<ChildInfo> childInfos = childInfoMapper.selectByChildIds(List.of(1L));
        if ('非' != childInfos.get(0).getRegistration())
            throw new TestException("The first Child is not '非");
    }
}
