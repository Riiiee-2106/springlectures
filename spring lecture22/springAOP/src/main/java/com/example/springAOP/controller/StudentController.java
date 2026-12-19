package com.example.springAOP.controller;

import com.example.springAOP.dto.Student;
import com.example.springAOP.service.StudentService;
import com.example.springAOP.service.StudentServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {



    private StudentService studentService;

    public StudentController(StudentServiceImpl studentService){
        this.studentService = studentService;
    }


    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        student.setMessage("Student created successfully");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(student);
    }
}