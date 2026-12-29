package com.bit.book.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * Created with IntelliJ IDEA.
 * Description:
 * User: CoderYanger
 * Date: 2026-11-24
 * Time: 22:04
 */
@Slf4j
@Aspect
@Component//交给Spring进行管理
public class TimeAspect {
    //指定当前代码生效范围:所有Controller方法
    //第一个*表示类名,第二个*表示方法,表示在这个类的所有方法都生效
    @Around("execution(* com.bit.book.controller.*.*(..))")
    public Object timeRecord(ProceedingJoinPoint pjp) throws Throwable {
        //pjp:目标方法
        //1.记录开始时间
        long start = System.currentTimeMillis();
        //2.执行目标方法
        Object proceed = pjp.proceed();
        //3.记录结束时间
        long end = System.currentTimeMillis();
        //pjp.getSignature().toString():方法签名
        log.info(pjp.getSignature().toString()+"耗时:"+(end-start)+"ms");
        return proceed;
    }
}
