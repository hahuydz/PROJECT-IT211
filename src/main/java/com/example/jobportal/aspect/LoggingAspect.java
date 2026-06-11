package com.example.jobportal.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* com.example.jobportal.service.*.*(..))")
    public void logBeforeMethod(JoinPoint joinPoint) {
        log.info("🚀 Method called: {} - Parameters: {}",
                joinPoint.getSignature().getName(),
                joinPoint.getArgs());
    }

    @AfterReturning(pointcut = "execution(* com.example.jobportal.service.ApplicationService.applyForJob(..))", returning = "result")
    public void logApplicationSubmission(JoinPoint joinPoint, Object result) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth != null ? auth.getName() : "Unknown";

        log.info("📝 AOP LOG: Candidate [{}] submitted an application. Result: {}",
                email, result);
    }

    @AfterReturning(pointcut = "execution(* com.example.jobportal.service.JobService.createJob(..))", returning = "result")
    public void logJobCreation(JoinPoint joinPoint, Object result) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth != null ? auth.getName() : "Unknown";

        log.info("📝 AOP LOG: Employer [{}] created a new job posting. Result: {}",
                email, result);
    }

    @AfterThrowing(pointcut = "execution(* com.example.jobportal.service.*.*(..))", throwing = "exception")
    public void logException(JoinPoint joinPoint, Exception exception) {
        log.error("❌ Exception in method: {} - Error: {}",
                joinPoint.getSignature().getName(),
                exception.getMessage());
    }
}