package personal.sun.project.hospital.webserver.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;

@Aspect
@Component
public class TimeRecorder {
    private final ThreadLocal<Long> threadLocal = new ThreadLocal<>();
    private final long ATTENTION_TIME = 4 * 1000;

    @Before("execution(* personal.sun.project.hospital.webserver.controller.AssessController.*(..)) || execution(* personal.sun.project.hospital.webserver.controller.StatisticsController.*(..))")
    public void beforeServiceMethodExecution() {
        threadLocal.set(System.currentTimeMillis());
    }

    @After("execution(* personal.sun.project.hospital.webserver.controller.AssessController.*(..)) || execution(* personal.sun.project.hospital.webserver.controller.StatisticsController.*(..))")
    public void afterServiceMethodExecution(JoinPoint joinPoint) {
        long diffTimeMillis = System.currentTimeMillis() - threadLocal.get();
        threadLocal.remove();
        logExecuteTime(joinPoint, diffTimeMillis);
    }

    private void logExecuteTime(JoinPoint joinPoint, long diffTimeMillis) {
        Class<?> targetClass = joinPoint.getTarget().getClass();
        Logger logger = getLogger(targetClass);
        if (diffTimeMillis > ATTENTION_TIME)
            logger.warn("{}:{} [{}ms]", targetClass.getName(), joinPoint.getSignature().getName(), diffTimeMillis);
        else
            logger.info("{}:{} [{}ms]", targetClass.getName(), joinPoint.getSignature().getName(), diffTimeMillis);
    }

    private Logger getLogger(Class<?> targetClass) {
        Logger logger;
        try {
            Field loggerField = targetClass.getDeclaredField("logger");
            loggerField.setAccessible(true);
            logger = (Logger) loggerField.get(null);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
        return logger;
    }
}
