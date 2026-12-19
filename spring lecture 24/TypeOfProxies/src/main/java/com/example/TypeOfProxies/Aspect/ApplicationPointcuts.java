package com.example.TypeOfProxies.Aspect;

import org.aspectj.lang.annotation.Pointcut;

public class ApplicationPointcuts {

    @Pointcut("within(com.example.TypeOfProxies.controller..*)")
    public void controllerLayer(){
        //empty body
    }

    @Pointcut("within(com.example.TypeOfProxies.service..*)")
    public void serviceLayer(){
        //empty body
    }

    @Pointcut("execution(public * * (..))")
    public void publicMethod(){
        //empty body
    }

    @Pointcut("serviceLayer()  && publicMethod()")
    public void publicServiceMethod(){
        //empty body
    }

    @Pointcut("execution(* *.get* (..))")
    public void getterMethod(){
        //empty body
    }


}
