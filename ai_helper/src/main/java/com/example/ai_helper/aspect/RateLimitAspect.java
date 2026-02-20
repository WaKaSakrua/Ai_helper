package com.example.ai_helper.aspect;

import com.example.ai_helper.annotation.RateLimit;
import com.example.ai_helper.exception.RateLimitException;
import com.google.common.util.concurrent.RateLimiter;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
/**
 * 限流切面
 * 使用AOP实现接口限流
 */
@Aspect
@Component
@Slf4j
public class RateLimitAspect {
    // 存储不同方法对应的RateLimiter
    private final ConcurrentHashMap<String, RateLimiter> rateLimiterMap = new ConcurrentHashMap<>();
    /**
     * 环绕通知，处理限流逻辑
     */
    @Around("@annotation(rateLimit)")
    public Object around(ProceedingJoinPoint joinPoint, RateLimit rateLimit) throws Throwable {
        // 获取方法名作为限流key
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String rateLimitKey = className + ":" + methodName;

        // 获取或创建RateLimiter
        RateLimiter rateLimiter = rateLimiterMap.computeIfAbsent(rateLimitKey,
                key -> RateLimiter.create(rateLimit.permitsPerSecond()));

        log.debug("限流检查 - 方法: {}, 当前速率: {}/s", rateLimitKey, rateLimit.permitsPerSecond());

        // 尝试获取令牌，带超时时间
        boolean acquired = rateLimiter.tryAcquire(rateLimit.timeout(), TimeUnit.SECONDS);

        if (!acquired) {
            log.warn("请求被限流 - 方法: {}", rateLimitKey);
            throw new RateLimitException(rateLimit.message());
        }
        // 执行目标方法
        return joinPoint.proceed();
    }
}