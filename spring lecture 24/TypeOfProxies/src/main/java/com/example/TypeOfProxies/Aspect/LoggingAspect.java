package com.example.TypeOfProxies.Aspect;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {


//    @Before("this(com.example.TypeOfProxies.service.StudentService)")
//    public void logBeforeMethod(){
//        System.out.println("Method Intercepted");
//    }


    @Before("target(com.example.TypeOfProxies.service.StudentService)")
    public void logBeforeMethod(){
        System.out.println("Method Intercepted");
    }

//    @Before("args(com.example.TypeOfProxies.dto.Student)"+
//    "&&"+
//    "within(com.example.TypeOfProxies.service..*)")
//    public void logBeforeMethod2(){
//        System.out.println("Method Intercepted");
//    }

//    @Before("@args(jdk.jfr.Timestamp)"+
//    "&&" +
//    "within(com.example.TypeOfProxies.service..*)")
//    public void logBeforeMethod2(){
//        System.out.println("Method Intercepted");
//    }


//    @Before("@target(org.springframework.stereotype.Service")
//    public void logBeforeMethod(){
//        System.out.println("method Intercepted");
//    }


//    @Before("@within(org.springframework.stereotype.Service")
//    public void logBeforeMethod(){
//        System.out.println("method Intercepted");
//    }

//    @Pointcut("within(com.example.TypeOfProxies.service..*)"+
//            "&&" +
//            "execution(public * * (..))")
//    public void logPublicServiceMethod(){
//
//    }
//
//
//    @Before("com.example.TypeOfProxies.Aspect.ApplicationPointcuts.publicServiceMethod()")
//    public void logBeforeMethod(){
//        System.out.println("Method Intercepted");
//    }


//    @Before("within (com.example.TypeOfProxies.service..*)" +
//            "&&" +
//            "execution(public  * * (..))")
//    public void logBeforeMethod(){
//        System.out.println("Method Intercepted");
//    }

//    @Before("bean(studentService)|| bean(studentController)")
//    public void logBeforeMethod(){
//        System.out.println("Method Intercepted");
//    }

//    @Before("@annotation(jdk.jfr.Timestamp)")
//    public void logBeforeMethod(){
//        System.out.println("method intercepted");
//    }

//    @Around("@annotation(jdk.jfr.Timestamp")
//    public void evaluateTimeMethod(ProceedingJoinPoint joinPoint){
//        long startTime = System.currentTimeMillis();
//
//        joinPoint.proceed();
//        long endTime = System.currentTimeMillis();
//        System.out.println(endTime - startTime);
//    }



//    @Before("within(com.example.TypeOfProxies.service.*)")
//    public void logBeforeMethod(){
//        System.out.println("method intercepted");
//    }

//    @Before("execution(* com.example.TypeOfProxies.service.StudentService.*(..))")
//    public void logBeforeMethod(){
//        System.out.println("method intercepted");
//    }


//    @Before("execution(com.example.TypeOfProxies.dto.Student "+
//    "com.example.TypeOfProxies.service.StudentService.createStudent(" +
//            "com.example.TypeOfProxies.dto.Student))")
//    public void logBeforeMethod2(){
//        System.out.println("method intercepted");
//    }
}
