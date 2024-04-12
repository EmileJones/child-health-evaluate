package personal.sun.project.hospital.webserver.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import personal.sun.project.hospital.entity.User;
import personal.sun.project.hospital.webserver.authenticate.LoginService;
import personal.sun.project.hospital.webserver.entity.vo.R;

import java.util.Map;
import java.util.Objects;

@RestController
public class LoginController {
    private final static Logger logger = LoggerFactory.getLogger(LoginController.class);
    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
    public R login(String userName, String password) {
        if (Objects.isNull(userName) || Objects.isNull(password)) {
            return R.error(HttpStatus.FORBIDDEN.value(), "用户名或密码不能为空");
        }
        User user = new User();
        user.setUserName(userName);
        user.setPassword(password);
        return R.success(Map.of("token", loginService.login(user)));
    }
}
