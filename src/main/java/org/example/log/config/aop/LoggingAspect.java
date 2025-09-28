package org.example.log.config.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.log.config.annotation.Logging;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // TODO refactor : @annotation to PointCut
    @Around("@annotation(logging)")
    public Object loggingTest(ProceedingJoinPoint joinPoint, Logging logging){

        String fullSignature = joinPoint.getSignature().toLongString();

        Class<?> targetClass = joinPoint.getTarget().getClass();
        String className = targetClass.getName();
        String classSimpleName = targetClass.getSimpleName();

        String methodName = joinPoint.getSignature().getName();

        log.info("\nfullSignature: {}\nclassName: {}\nclassName: {}\nmethodName: {}\n",
                fullSignature, className, classSimpleName, methodName);

        Logger logger = LoggerFactory.getLogger(targetClass);
        logger.info("\nLoggerFactory\nfullSignature: {}\nclassName: {}\nclassName: {}\nmethodName: {}\n",
                fullSignature, className, classSimpleName, methodName);

        try {
            return joinPoint.proceed();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }

    }
}
