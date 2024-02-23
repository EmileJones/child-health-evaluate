package personal.sun.project.hospital.service;

import personal.sun.project.hospital.entity.User;

public interface ILoginService {
    /**
     * 登录
     * @param user 用户信息
     * @return Token
     */
    String login(User user);
}
