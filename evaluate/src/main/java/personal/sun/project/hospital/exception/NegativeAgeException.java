package personal.sun.project.hospital.exception;

public class NegativeAgeException extends CanBeResolvedException{
    public NegativeAgeException() {
    }

    public NegativeAgeException(String message) {
        super(message);
    }

    public NegativeAgeException(String message, Throwable cause) {
        super(message, cause);
    }

    public NegativeAgeException(Throwable cause) {
        super(cause);
    }

    public NegativeAgeException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
