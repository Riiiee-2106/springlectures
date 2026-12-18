package com.example.FiltersDemo.service;


import com.example.FiltersDemo.dto.StudentDto;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void createStudent(StudentDto student){
        System.out.println("student created");
        System.out.println(student.getName());
        System.out.println(student.getEmail());
//
//
//        try{
//            Thread.sleep(2000);
//        }
//        catch(Exception e){
//
//        }
    }
}
