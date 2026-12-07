package org.example.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Aspect
@Component
@Order(1)
public class Cash {
    Map<Object, Object> cache = new HashMap<>();

    @Around("@annotation(org.example.annotation.myCacheable)")

    public Object cacheMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Joining caching");
        Object[] args = joinPoint.getArgs();
        String key = joinPoint.getArgs()[0].toString(); // Assuming the first argument is used as the cache key
        if (cache.containsKey(key)) {
            System.out.println("Returning cached result for key: " + key);
            return cache.get(key);
        } else {
            Object result = joinPoint.proceed();
            cache.put(key, result);
            return result;
        }
    }
}
