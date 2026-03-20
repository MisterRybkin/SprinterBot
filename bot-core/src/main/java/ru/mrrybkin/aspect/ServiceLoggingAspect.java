package ru.mrrybkin.aspect;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/** Аспект сервис для логирования */
@Aspect
@Component
@Slf4j
public class ServiceLoggingAspect {

    /**
     * Логирование вокруг метода
     *
     * @param joinPoint информация о перехвате
     * @return результат выполнения метода
     */
    @SneakyThrows
    @Around("@annotation(ru.mrrybkin.aspect.LogMethodAround)")
    public Object logServiceMethod(ProceedingJoinPoint joinPoint) {
        var methodName = joinPoint.getSignature().toShortString();
        var args = joinPoint.getArgs();

        log.info("Вход в метод {} с аргументами {}", methodName, args);

        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();

            long duration = System.currentTimeMillis() - start;
            log.info("Метод {} завершён успешно за {} ms", methodName, duration);

            return result;
        } catch (Exception ex) {
            long duration = System.currentTimeMillis() - start;
            log.error("Метод {} завершился ошибкой за {} ms", methodName, duration, ex);
            throw ex;
        }
    }

    /**
     * Логирование DEBUG вокруг метода
     *
     * @param joinPoint информация о перехвате
     * @return результат выполнения метода
     */
    @SneakyThrows
    @Around("@annotation(ru.mrrybkin.aspect.LogDebugMethodAround)")
    public Object logDebugServiceMethod(ProceedingJoinPoint joinPoint) {
        var methodName = joinPoint.getSignature().toShortString();
        var args = joinPoint.getArgs();

        log.debug("Вход в метод {} с аргументами {}", methodName, args);

        long start = System.currentTimeMillis();
        try {
            Object result = joinPoint.proceed();

            long duration = System.currentTimeMillis() - start;
            log.debug("Метод {} завершён успешно за {} ms", methodName, duration);

            return result;
        } catch (Exception ex) {
            long duration = System.currentTimeMillis() - start;
            log.error("Метод {} завершился ошибкой за {} ms", methodName, duration, ex);
            throw ex;
        }
    }
}
