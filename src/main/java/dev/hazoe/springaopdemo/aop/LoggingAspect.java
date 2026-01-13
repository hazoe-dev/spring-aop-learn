package dev.hazoe.springaopdemo.aop;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LoggingAspect {

    // Match tất cả method public trong JobService
    @Pointcut("execution(* dev.hazoe.springaopdemo.service.JobService.*(..))")
    public void jobServiceMethods() {}

    @Before("jobServiceMethods()")
    public void logBefore(JoinPoint joinPoint) {
        log.info("Before method: {} with args {}", joinPoint.getSignature(), joinPoint.getArgs());
    }

    @After("jobServiceMethods()")
    public void logAfter(JoinPoint joinPoint) {
        log.info("After method: {}", joinPoint.getSignature());
    }

    @AfterReturning(pointcut = "jobServiceMethods()", returning = "result")
    public void logAfterReturning(JoinPoint joinPoint, Object result) {
        log.info("Method executed successfully: {} with result={}", joinPoint.getSignature(), result);
    }

    @AfterThrowing(pointcut = "jobServiceMethods()", throwing = "ex")
    public void logAfterThrowing(JoinPoint joinPoint, Exception ex) {
        log.error("Method crashed: {} with exception={}", joinPoint.getSignature(), ex.getMessage(), ex);
    }

    @PostConstruct
    public void init() {
        log.info("LoggingAspect initialized");
    }
}
