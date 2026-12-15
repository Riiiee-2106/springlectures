package com.example.springbootCRUDProject.service;


import com.example.springbootCRUDProject.entity.Student;
import com.example.springbootCRUDProject.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

//    1.End point listen(/app/students POST)
    public Student createStudent(Student studentReq){
//        business logic
        System.out.println("inside student service");

//        store to db
        Student studentResp = studentRepository.saveStudent(studentReq);
        System.out.println("exiting student service");
        return studentResp;

    }

//    business logic

//    interact with db to store

//    response back to client(postman)

}
