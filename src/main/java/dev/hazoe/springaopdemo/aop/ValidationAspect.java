package dev.hazoe.springaopdemo.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
@Order(1)
public class ValidationAspect {

    @Around("execution(* dev.hazoe.springaopdemo.service.JobService.getJob(int))")
    public Object validate(ProceedingJoinPoint joinPoint) throws Throwable {

        int postId = (Integer) joinPoint.getArgs()[0];

        if (postId < 0) {
            log.warn("Invalid postId: {}", postId);
            throw new IllegalArgumentException("postId must be positive");
        }

        return joinPoint.proceed();
    }

}
