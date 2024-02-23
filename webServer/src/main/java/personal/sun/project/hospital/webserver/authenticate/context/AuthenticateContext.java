package personal.sun.project.hospital.webserver.authenticate.context;

import personal.sun.project.hospital.entity.User;

public interface AuthenticateContext {
    void set(User user);

    Long getUserId();

    String getUsername();
}
