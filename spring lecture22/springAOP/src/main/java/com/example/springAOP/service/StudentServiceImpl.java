package com.example.springAOP.service;

import com.example.springAOP.dto.Student;
import com.example.springAOP.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements  StudentService{

    private StudentRepository studentRepository;


    public StudentServiceImpl(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }



    public void createStudent(Student student){
//        System.out.println("StudentService: createStudent called");

//        try{
//            Thread.sleep(2000);
//        }
//        catch(Exception e){
//
//        }
        studentRepository.save(student);



//        long start = System.currentTimeMillis();
//
//        long end = System.currentTimeMillis();
//
//        long duration = end-start;

//     studentRepository.save(student);

//     return studentResponseDto;

    }


}
