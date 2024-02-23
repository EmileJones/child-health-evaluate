package personal.sun.project.hospital.exception;

public class CanNotBeResolvedException extends RuntimeException{
    public CanNotBeResolvedException() {
    }

    public CanNotBeResolvedException(String message) {
        super(message);
    }

    public CanNotBeResolvedException(String message, Throwable cause) {
        super(message, cause);
    }

    public CanNotBeResolvedException(Throwable cause) {
        super(cause);
    }

    public CanNotBeResolvedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
