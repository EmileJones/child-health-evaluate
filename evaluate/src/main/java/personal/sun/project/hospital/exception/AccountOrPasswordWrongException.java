package personal.sun.project.hospital.exception;


public class AccountOrPasswordWrongException extends AuthenticateException {
    public AccountOrPasswordWrongException() {
    }

    public AccountOrPasswordWrongException(String message) {
        super(message);
    }

    public AccountOrPasswordWrongException(String message, Throwable cause) {
        super(message, cause);
    }

    public AccountOrPasswordWrongException(Throwable cause) {
        super(cause);
    }

    public AccountOrPasswordWrongException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
