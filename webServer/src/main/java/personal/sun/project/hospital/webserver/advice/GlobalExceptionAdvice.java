package personal.sun.project.hospital.webserver.advice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import personal.sun.project.hospital.exception.AuthenticateException;
import personal.sun.project.hospital.exception.CanBeResolvedException;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.webserver.entity.vo.R;

@RestControllerAdvice
public class GlobalExceptionAdvice {
    private static Logger logger = LoggerFactory.getLogger(GlobalExceptionAdvice.class);

    @ExceptionHandler(AuthenticateException.class)
    @ResponseStatus(HttpStatus.OK)
    public R handleNormalApplicationException(AuthenticateException exception) {
        return R.error(HttpStatus.FORBIDDEN.value(), exception.getMessage());
    }

    @ExceptionHandler(IllegalExcelFormatException.class)
    @ResponseStatus(HttpStatus.OK)
    public R handleNormalApplicationException(IllegalExcelFormatException exception) {
        return R.error(exception.getMessage(), exception.getInvalidCells());
    }

    @ExceptionHandler(CanBeResolvedException.class)
    @ResponseStatus(HttpStatus.OK)
    public R handleNormalApplicationException(CanBeResolvedException exception) {
        return R.error(exception.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleNormalApplicationException(Exception exception) {
        exception.printStackTrace();
        logger.error("An unknown exception", exception);
        return exception.getClass() + ": " + exception.getMessage();
    }
}
