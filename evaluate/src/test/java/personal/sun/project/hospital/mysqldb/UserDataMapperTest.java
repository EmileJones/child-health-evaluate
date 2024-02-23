package personal.sun.project.hospital.mysqldb;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserDataMapperTest {
    @Autowired
    UserDataMapper userDataMapper;

    @Test
    public void Test(){
        userDataMapper.selectUser("admin","123456");
    }
}