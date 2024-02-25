package personal.sun.project.hospital.mysqldb;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import personal.sun.project.hospital.entity.ChildInformation;
import personal.sun.project.hospital.enumeration.InspectType;
import personal.sun.project.hospital.exception.TestException;
import personal.sun.project.hospital.mysqldb.db.TestDB;
import personal.sun.project.hospital.service.IChildrenDBService;

import java.util.Date;
import java.util.List;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ChildrenMysqlServiceTest {
    @Autowired
    private IChildrenDBService childrenDBService;
    @Autowired
    private TestDB testDB;

    @Test
    @Order(1)
    public void testInsert() {
        List<ChildInformation> childInformations = testDB.getChildInformations();
<<<<<<< HEAD
        childrenDBService.insertChildren(childInformations, 1);
        childrenDBService.insertChildren(childInformations, 1);
=======
        childrenDBService.insertChildren(childInformations, 1L);
        childrenDBService.insertChildren(childInformations, 1L);
>>>>>>> develop
    }

    @Test
    @Order(2)
    public void testInsert2() {
        List<ChildInformation> childInformations = testDB.getChildInformations();
        ChildInformation childInformation = childInformations.get(0);
        childInformation.setFatherName("孙");
        childInformation.getInspectInfos().get(0).setInspectType(InspectType.IN_RANGE);
        childInformation.getInspectInfos().get(0).setHeight(20F);
<<<<<<< HEAD
        childrenDBService.insertChildren(childInformations, 1);
=======
        childrenDBService.insertChildren(childInformations, 1L);
>>>>>>> develop
    }

    @Test
    @Order(3)
    public void testGetAllDataOfChildrenByIdentity() {
<<<<<<< HEAD
        List<ChildInformation> allDataOfChildrenByIdentity = childrenDBService.getAllDataOfChildrenByIdentity(List.of("111111111111111111"), 1);
=======
        List<ChildInformation> allDataOfChildrenByIdentity = childrenDBService.getAllDataOfChildrenByIdentity(List.of("111111111111111111"), 1L);
>>>>>>> develop
        System.out.println(allDataOfChildrenByIdentity);
    }

    @Test
    @Order(4)
    public void testGetAllDataOfChildrenByName() {
<<<<<<< HEAD
        List<ChildInformation> allDataOfChildrenByIdentity = childrenDBService.getAllDataOfChildrenByName("wxk", 1);
=======
        List<ChildInformation> allDataOfChildrenByIdentity = childrenDBService.getAllDataOfChildrenByName("wxk", 1L);
>>>>>>> develop
        if (allDataOfChildrenByIdentity.isEmpty())
            throw new TestException("Can not select by name");
        if (allDataOfChildrenByIdentity.get(0).getInspectInfos().isEmpty())
            throw new TestException("Can not select the inspect info");
    }

    @Test
    @Order(5)
    public void testGetAllDataOfChildrenByYear() {
<<<<<<< HEAD
        List<ChildInformation> allDataOfChildrenByIdentity = childrenDBService.getAllDataOfChildrenByYear(2008, 1);
=======
        List<ChildInformation> allDataOfChildrenByIdentity = childrenDBService.getAllDataOfChildrenByYear(2008, 1L);
>>>>>>> develop
        if (allDataOfChildrenByIdentity.isEmpty())
            throw new TestException("Can not select by year");
        if (allDataOfChildrenByIdentity.get(0).getInspectInfos().isEmpty())
            throw new TestException("Can not select the inspect info");
    }

    @Test
    @Order(6)
    public void testUpdate() {
        ChildInformation childInformation = new ChildInformation();
        childInformation.setId(1L);
        childInformation.setMotherName("wang");
        childrenDBService.updateChild(childInformation);
    }
}
