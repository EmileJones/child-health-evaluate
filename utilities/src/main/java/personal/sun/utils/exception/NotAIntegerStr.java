package personal.sun.utils.exception;

public class NotAIntegerStr extends Exception {
    public NotAIntegerStr() {
    }

    public NotAIntegerStr(String message) {
        super(message);
    }

    public NotAIntegerStr(String message, Throwable cause) {
        super(message, cause);
    }

    public NotAIntegerStr(Throwable cause) {
        super(cause);
    }

    public NotAIntegerStr(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
