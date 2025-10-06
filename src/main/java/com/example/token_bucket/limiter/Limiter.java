package com.example.token_bucket.limiter;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;




@Target({ElementType.METHOD})  //此注解只能标注在方法上
@Retention(RetentionPolicy.RUNTIME)   //在运行时被aop拦截
public @interface Limiter {
    //暂时不添加任何属性
}
