package personal.sun.project.hospital.mysqldb;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import personal.sun.project.hospital.exception.TestException;
import personal.sun.project.hospital.mysqldb.db.TestDB;
import personal.sun.project.hospital.mysqldb.entity.InspectInfo;

import java.util.Date;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class InspectInfoMapperTest {
    @Autowired
    private InspectInfoMapper inspectInfoMapper;
    @Autowired
    private TestDB testDB;

    @Test
    @Order(1)
    public void testInsert() {
        int insert = inspectInfoMapper.insert(testDB.getInspectInfos());
        if (insert != testDB.getInspectInfos().size())
            throw new TestException("Insert number is not " + testDB.getInspectInfos().size());
    }

    @Test
    @Order(2)
    public void testSelectByChildrenId() {
        List<InspectInfo> inspectInfos = inspectInfoMapper.selectByChildrenId(List.of(1L));
        System.out.println(inspectInfos);
        if (inspectInfos.isEmpty())
            throw new TestException("Can not find inspect info");
    }

    @Test
    @Order(3)
    public void testSelectByChildrenIdentitiesAndInspectTime() {
        InspectInfo condition = new InspectInfo();
        condition.setInspectTime(new Date(2018, 10, 27));
        condition.setChildIdentity("140423200210270054");
        List<InspectInfo> inspectInfos = inspectInfoMapper.selectByChildIdentityAndInspectTime(List.of(condition));
        if (inspectInfos.size() != 1)
            throw new TestException("The number of inspect info is not 1");
    }

    @Test
    @Order(3)
    public void testSelect() {
        InspectInfo condition = new InspectInfo();
<<<<<<< HEAD
        condition.setUserId(1);
=======
        condition.setUserId(1L);
>>>>>>> develop
        List<InspectInfo> inspectInfos = inspectInfoMapper.select(condition);
        if (inspectInfos.isEmpty())
            throw new TestException("Can not select inspect info");
    }

    @Test
    @Order(4)
    public void testUpdate() {
        InspectInfo condition = new InspectInfo();
        condition.setId(1L);
        condition.setHb(20.5F);
        int update = inspectInfoMapper.update(condition);
        if (update != 1)
            throw new TestException("The number of update info is failure");
    }
}
