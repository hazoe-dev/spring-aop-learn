package dev.hazoe.springaopdemo.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class PerformanceMonitorAspect {
    @Around("execution(* dev.hazoe.springaopdemo.service.JobService.*(..))")
    public Object monitorTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.nanoTime();

        try {
            return joinPoint.proceed();
        } finally {
            long end = System.nanoTime();
            //1 millisecond (ms) = 1,000,000 nanoseconds (ns)
            long timeMs = (end - start) / 1_000_000 ;

            log.info(
                    "PERFORMANCE | {} | {} ms",
                    joinPoint.getSignature().toShortString(),
                    timeMs
            );
        }
    }
}
