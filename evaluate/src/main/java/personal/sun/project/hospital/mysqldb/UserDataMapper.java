package personal.sun.project.hospital.mysqldb;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import personal.sun.project.hospital.entity.User;

@Mapper
public interface UserDataMapper {
    User selectUser(@Param("userName") String userName,@Param("password") String password);


    boolean updateUserInfo(User user);
}
