package hello.hello_spring.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

//@Component
@Aspect
public class TimeTraceAop {

    @Around("execution(* hello.hello_spring.members.service..*(..))")
    public Object execute(ProceedingJoinPoint proceedingJoinPoint) throws Throwable{

        Long currTime = System.currentTimeMillis();
        System.out.println("START: " + proceedingJoinPoint.toString());
        try{
           return proceedingJoinPoint.proceed();
        }finally {
            Long endTime = System.currentTimeMillis();
            System.out.println("END: "+ proceedingJoinPoint.toString() + " | Time Taken: "+ (endTime-currTime)+ " ms");
        }

    }
}
