package com.example.AopPointcutsAndProxy.aspect;


import com.example.AopPointcutsAndProxy.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
@Aspect
public class LoggingAspect {


//    @Around(value = "execution(* com.example.AopPointcutsAndProxy.service.StudentService.createStudent(..))")
//    public Object logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        System.out.println("Starting : " + joinPoint.getSignature().getName());
//
////            Student student = (Student) joinPoint.proceed();
//

    /// /        System.out.println("after target method");
//
//        try {
//            Object result = joinPoint.proceed();
//
//            System.out.println("execution successful");
//
//            return result;
//        } catch (Exception e) {
//            System.out.println("Execution failed: "+e.getMessage());
//            throw e;
//        }
//
//        finally {
//            System.out.println("execution completed");
//
//
//    }

//
//        student.setAge(31);
//        student.setName("richa");

//        return student;
    @Around(value = "execution(* com.example.AopPointcutsAndProxy.service.StudentService.createStudent(..))")
    public Object logAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {

//       Object[]arr =  joinPoint.getArgs();
//       String originalString = (String) arr[0];
//
//
//       String modifiedString = originalString.toUpperCase();
//       Object[]modifiedArr = {
//           modifiedString
//        };
//        String returnType = (String)joinPoint.proceed(modifiedArr);
//        returnType = returnType+" : String intercepted";
//        return returnType;

        Object return1 = joinPoint.proceed();
        System.out.println("intercepted request calling again");

        Object return2 = joinPoint.proceed();
        return return2;
    }
}

//    @AfterThrowing(
//            pointcut = "execution(* com.example.AopPointcutsAndProxy.service.StudentService.createStudent(..))",throwing = "ex"
//    )
//    public String logAfterThrowingMethod(RuntimeException ex){
//        System.out.println("An exception Occured of type : "+ex.getClass().getName());
//
//        System.out.println("An exception Message: "+ex.getMessage());
//
//        return "done!";
//    }

//    @AfterReturning(
//            pointcut = "execution(" +
//                    "* com.example.AopPointcutsAndProxy.service.StudentService.createStudent(..))",
//            returning = "result"
//    )





    //public void logAfterReturningMethod(Student result) {
//        String s = "Student created successfully: " + result;
//        System.out.println(s);

//        result.setName("Rohit");
//        result.setAge(21);
//
//        System.out.println("Intercepted createStudent()");
//    }

//        System.out.println("logAfterReturning called");


//        System.out.println("target method returned : "+result);





//    @Before("execution(String com.example.AopPointcutsAndProxy.service.StudentService.createStudent())")
//    public void logBeforeMethod(JoinPoint joinPoint){
//
//
//        Object[]arr = joinPoint.getArgs();
//
//
//        System.out.println("student is going to be saved");

//        boolean allowed = false;
//
//
//        if(!allowed){
//            throw new RuntimeException("Method execution not allowed");
//        }


