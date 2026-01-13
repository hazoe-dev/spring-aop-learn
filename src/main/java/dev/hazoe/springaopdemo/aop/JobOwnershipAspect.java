package dev.hazoe.springaopdemo.aop;

import dev.hazoe.springaopdemo.security.SecurityContext;
import dev.hazoe.springaopdemo.security.UserPrincipal;
import dev.hazoe.springaopdemo.service.JobService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.nio.file.AccessDeniedException;

@Component
@Aspect
@Slf4j
@RequiredArgsConstructor
public class JobOwnershipAspect {

    private final JobService jobService;

    @Around("@annotation(dev.hazoe.springaopdemo.security.RequireJobOwner)")
    public Object checkOwnership(ProceedingJoinPoint joinPoint) throws Throwable {

        Object[] args = joinPoint.getArgs();
        int jobId = (Integer) args[0]; // giả định param đầu tiên là jobId

        UserPrincipal user = SecurityContext.getCurrentUser();

        log.info("Checking ownership: user={}, jobId={}",
                user.getUserId(), jobId);

        if (!jobService.isOwner(jobId, user.getUserId())) {
            log.warn("Access denied: user={} is not owner of job={}",
                    user.getUserId(), jobId);

            throw new AccessDeniedException("You are not owner of this job");
        }

        return joinPoint.proceed();
    }
}

