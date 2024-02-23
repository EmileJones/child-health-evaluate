package personal.sun.project.hospital.exception;

public class CanBeResolvedException extends RuntimeException {
    public CanBeResolvedException() {
    }

    public CanBeResolvedException(String message) {
        super(message);
    }

    public CanBeResolvedException(String message, Throwable cause) {
        super(message, cause);
    }

    public CanBeResolvedException(Throwable cause) {
        super(cause);
    }

    public CanBeResolvedException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
