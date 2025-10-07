package com.example.demo.interceptor;

import com.example.demo.exception.RateLimitExceededException;
import com.google.common.util.concurrent.RateLimiter;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

@Aspect
@Component
@Slf4j
public class RateLimitAspect {
    private ConcurrentHashMap<String, RateLimiter> RATE_LIMITER  = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, RateLimiter> GLOBAL_RATE_LIMITER = new ConcurrentHashMap();

    @Pointcut("@annotation(com.example.demo.interceptor.Limiting)")
    public void serviceLimit() {
    }
    
    @Pointcut("@annotation(com.example.demo.interceptor.GlobalLimiting)")
    public void serviceLimitGlobal() {
    }

    @Around("serviceLimitGlobal()")
    public Object aroundGlobal(ProceedingJoinPoint point) throws Throwable {        
        MethodSignature msig = (MethodSignature) point.getSignature();
        String functionName = msig.getName(); 

        String key = functionName;
        RateLimiter rateLimiter = RATE_LIMITER.computeIfAbsent(key, k -> RateLimiter.create(getLimitNum(msig)));
        
        if (rateLimiter.tryAcquire()) {
            return point.proceed();
        } else {
            throw new RateLimitExceededException("Too many requests");
        }
    }


    @Around("serviceLimit()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();
        String clientIp = request.getRemoteAddr();
        MethodSignature msig = (MethodSignature) point.getSignature();
        String functionName = msig.getName();

        Object[] args = point.getArgs();
        
        String testId = args.length > 0 ? String.valueOf(args[0]) : "default"; 

        String key = clientIp + "::" + functionName + "::" + testId;
        
        RateLimiter rateLimiter = GLOBAL_RATE_LIMITER.computeIfAbsent(key, k -> RateLimiter.create(getLimitNum(msig)));
        
        if (rateLimiter.tryAcquire()) {
            return point.proceed();
        } else {
            throw new RateLimitExceededException("Too many requests from IP: " + clientIp);
        }
    }

    private double getLimitNum(MethodSignature msig) {
        Limiting annotation = msig.getMethod().getAnnotation(Limiting.class);
        return annotation.limitNum();
    }

}