package personal.sun.project.hospital.webserver.authenticate.context;

public class AuthenticateContextHolder {
    private static AuthenticateContext context;

    static {
        context = new ThreadLoadAuthenticateContext();
    }

    public static AuthenticateContext getContext() {
        return context;
    }
}
