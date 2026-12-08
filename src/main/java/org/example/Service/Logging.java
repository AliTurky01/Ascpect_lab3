package org.example.Service;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Logging {

    @Before("execution(* org.example.Service.AccountService.*(..))")
    public void logBefore(JoinPoint jp)
    {
        System.out.println("Before" + jp.getSignature());
    }
    @After("execution(* org.example.Service.AccountService.*(..))")
    public void logAfter(JoinPoint jp)
    {
        System.out.println("After(finally)"+ jp.getSignature());
    }
    @AfterThrowing(
            pointcut = "execution(* org.example.Service.AccountService.*(..))",
            throwing = "ex"
    )
    public void logFailed(JoinPoint jp ,Exception ex)
    {
        System.out.println("Error in" + jp.getSignature() + " " + ex.getMessage());
    }
    @AfterReturning(
            pointcut = "execution(* org.example.Service.AccountService.*(..))",
            returning = "result"
    )
    public void logSuccess(JoinPoint jp, int result)
    {
        System.out.println("Success " + jp.getSignature() + "returned"+ result );
    }
    @Around("execution(* org.example.Service.AccountService.*(..))")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable
    {
        System.out.println("Start");
        try {
             Object result = pjp.proceed();
            System.out.println("Method Invoked");
            return  result;
        }
        finally {
            System.out.println("END.");
        }

    }
}
