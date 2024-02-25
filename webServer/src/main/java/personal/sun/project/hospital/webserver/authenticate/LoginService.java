package personal.sun.project.hospital.webserver.authenticate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import personal.sun.project.hospital.entity.User;
import personal.sun.project.hospital.exception.AccountOrPasswordWrongException;
import personal.sun.project.hospital.mysqldb.UserDataMapper;
import personal.sun.project.hospital.service.ILoginService;
import personal.sun.project.hospital.webserver.utilities.TokenUtil;

import java.util.Objects;

@Service
public class LoginService implements ILoginService {

    @Autowired
    private UserDataMapper userMapper;

    @Override
    public String login(User user) {
        User loginUser = userMapper.selectUser(user.getUserName(), user.getPassword());
        if (Objects.isNull(loginUser))
            throw new AccountOrPasswordWrongException("账号或密码错误");

        return TokenUtil.generateToken(loginUser);
    }
}
