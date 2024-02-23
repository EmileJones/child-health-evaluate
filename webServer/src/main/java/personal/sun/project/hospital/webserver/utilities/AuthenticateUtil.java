package personal.sun.project.hospital.webserver.utilities;

import personal.sun.project.hospital.webserver.authenticate.context.AuthenticateContextHolder;

public class AuthenticateUtil {
    public static Long getUserId() {
        return AuthenticateContextHolder.getContext().getUserId();
    }

    public static String getUserName() {
        return AuthenticateContextHolder.getContext().getUsername();
    }
}
