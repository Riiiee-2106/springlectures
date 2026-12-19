package com.example.springAOP.service;


import org.springframework.stereotype.Component;


public class LoggingServiceUtil {

    public static void logStart(String className,String methodName){
        System.out.println("Executing -> "+ className+" : "+methodName);
    }

    public static void logEnd(String className,String methodName){
        System.out.println("finishing -> "+className+" : "+methodName);
    }

}
