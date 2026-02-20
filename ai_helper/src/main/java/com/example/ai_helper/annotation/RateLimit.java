package com.example.ai_helper.annotation;

import java.lang.annotation.*;

/**
 * 限流注解
 * 用于标记需要限流的接口方法
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RateLimit {
    /**
     * 令牌桶容量（每秒允许的请求数）
     */
    double permitsPerSecond() default 1.0;
    /**
     * 超时时间（秒）
     */
    long timeout() default 1;

    /**
     * 限流提示信息
     */
    String message() default "请求过于频繁，请稍后再试";
}