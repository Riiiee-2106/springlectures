package com.example.springbootCRUDProject.controller;


import com.example.springbootCRUDProject.entity.Student;
import com.example.springbootCRUDProject.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    StudentController(StudentService studentService){
        this.studentService = studentService;
    }


    @PostMapping ("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        System.out.println("inside student controller");
        Student createdStudent = studentService.createStudent(student);
        System.out.println("exiting student controller");
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);




    }

    //read Student

//    update Student

//    delete student

}
