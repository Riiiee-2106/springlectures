package com.example.CustomAnnotationsInAOP.aspect;
import com.example.CustomAnnotationsInAOP.annotations.TrackExecutionTime;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class SimpleAspect {


    @Around("@annotation(trackExecutionTime)")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint, TrackExecutionTime trackExecutionTime)throws Throwable{

    long startTime = System.currentTimeMillis();

    try{
        return joinPoint.proceed();
    }
    finally {
        long endTime= System.currentTimeMillis();
        long duration = endTime - startTime;

        String operation = trackExecutionTime.operation();


        if(operation.isBlank()){
            operation = joinPoint.getSignature().getName();
        }


        long warningThreshold = trackExecutionTime.warnAfter();

        if(duration >= warningThreshold){
            System.out.println("slow operation alert : "+ "Time Taken by "+operation+" : "+duration
                    );
        }

        else{
            System.out.println("Time Taken by "+operation+ " : "+duration);
        }

//        String methodName = joinPoint.getSignature().getName();

//        System.out.println();

    }


    }


//    @Around("@annotation(com.example.CustomAnnotationsInAOP.annotations.TrackExecutionTime)")
//    public Object measureExecutionTime(ProceedingJoinPoint joinPoint)throws  Throwable{
//        long startTime = System.currentTimeMillis();
//
//        try{
//           return joinPoint.proceed();
//
//        }
//        finally{
//            long endTime = System.currentTimeMillis();
//            long duration = endTime - startTime;
//
//            String methtodName = joinPoint.getSignature().getName();
//
//            System.out.println("Time Taken by "+methtodName+" : "+duration);
//        }
//    }


//    @Before("@annotation(jdk.jfr.Timestamp)")
//    public void logBeforeMethod(){
//        System.out.println("Method Intercepted");
//    }


//    @Before("execution(String "+"com.example.CustomAnnotationsInAOP.service.StudentService.getStudent(String))")
//    public void logBeforeMethod(){
//        System.out.println("Method Intercepted");
//    }
}
