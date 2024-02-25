package personal.sun.project.hospital.webserver.authenticate.context;

import personal.sun.project.hospital.entity.User;

public class ThreadLoadAuthenticateContext implements AuthenticateContext {
    private ThreadLocal<User> data = new ThreadLocal<>();

    @Override
    public void set(User user) {
        data.set(user);
    }

    @Override
    public Long getUserId() {
        return data.get().getId();
    }

    @Override
    public String getUsername() {
        return data.get().getUserName();
    }
}
