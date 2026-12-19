package com.example.AopPointcutsAndProxy.service;


import com.example.AopPointcutsAndProxy.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public Student createStudent(Student student) {


        System.out.println("student saved");
//        throw new RuntimeException("some error happened");
        return student;
    }

    public String dummyMethod(String s){
        System.out.println("dummy method called");
        return s;
    }

//        throw new RuntimeException("some error happened");
//
//        try{
//            throw new RuntimeException("some exception occured");
//        }
//        catch(RuntimeException e){
//
//        }
//        throw new RuntimeException(("some error occured"));
//        return student;

              //  "student saved";
    }
