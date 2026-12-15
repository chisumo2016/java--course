package com.chisumo.SpringBootApplicationDemo.Aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Pointcut("target(org.springframework.stereotype.Service) && @annotation(com.chisumo.SpringBootApplicationDemo.Service)") // the pointcut expression
    private void anyOldTransfer() {}

    @Around("anyOldTransfer()")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable{

        System.out.println("Aspect log called");
            /*method / joint point call **/
        Object result = joinPoint.proceed();
        System.out.println("Aspect after log called");

        return result;
    }
}
