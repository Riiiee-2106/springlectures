package com.example.TypeOfProxies.service;

import com.example.TypeOfProxies.dto.Student;
import jdk.jfr.Timespan;
import jdk.jfr.Timestamp;
import org.springframework.stereotype.Service;


@Service
public class StudentService implements StudentServiceInterface{


    //@Timestamp
    @Override
    public Student createStudent(Student student){
        System.out.println("student saved");
        return student;
    }

//        @Audit
//        @EvaluateTime
    @Override
    public String getStudent(String s ){
        System.out.println(s);
        return s;
    }

    public int dummyMethod(){
        return 0;
    }
}
