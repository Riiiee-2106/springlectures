package com.example.CustomAnnotationsInAOP.service;


import com.example.CustomAnnotationsInAOP.annotations.TrackExecutionTime;
import com.example.CustomAnnotationsInAOP.dto.Student;
import jdk.jfr.Timestamp;
import org.springframework.stereotype.Service;

@Service
public class StudentService {


    @TrackExecutionTime(warnAfter = 2000,
    operation =  "creating new student")
    public Student createStudent(Student student){
        System.out.println("Student saved");
        return student;
    }


    //@Timestamp
    //@Authenticate
    //@PerformLog
    @TrackExecutionTime(warnAfter = 1500,
    operation ="get student data"
    )
    public String getStudent(String s){

        try{
            Thread.sleep(2000);
        }catch (Exception e){}
        System.out.println(s);
        return s;
    }

    public int dummyMethod (){
        return 0;
    }
}
