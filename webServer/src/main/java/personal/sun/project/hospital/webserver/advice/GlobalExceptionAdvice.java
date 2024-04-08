package personal.sun.project.hospital.webserver.advice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import personal.sun.project.hospital.exception.AuthenticateException;
import personal.sun.project.hospital.exception.IllegalExcelFormatException;
import personal.sun.project.hospital.webserver.entity.vo.R;

@RestControllerAdvice
public class GlobalExceptionAdvice {
    @ExceptionHandler(AuthenticateException.class)
    @ResponseStatus(HttpStatus.OK)
    public R handleNormalApplicationException(AuthenticateException exception) {
        return R.error(HttpStatus.FORBIDDEN.value(), exception.getMessage());
    }

    @ExceptionHandler(IllegalExcelFormatException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public R handleNormalApplicationException(IllegalExcelFormatException exception) {
        return R.error(exception.getMessage(), exception.getInvalidCells());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String handleNormalApplicationException(Exception exception) {
        exception.printStackTrace();
        return exception.getClass().toString() + ": " + exception.getMessage();
    }
}
