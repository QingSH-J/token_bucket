package com.example.token_bucket.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import com.example.token_bucket.bucket.TokenBucket;

@Aspect
@Component
public class TokenBucketAop {
    //创建一个令牌桶实例
    private final TokenBucket tokenBucket = new TokenBucket(3, 2);

    /**
     * 定一个切点
     */
    @Pointcut("@annotation(com.example.token_bucket.limiter.Limiter)")
    public void limiterPointCut(){

    }

    @Around("limiterPointCut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable{
        if(tokenBucket.tryAcquire()){
            return joinPoint.proceed();
        }else{
            throw new RuntimeException("请求过于频繁,请稍后再试");
        }
    }
}
