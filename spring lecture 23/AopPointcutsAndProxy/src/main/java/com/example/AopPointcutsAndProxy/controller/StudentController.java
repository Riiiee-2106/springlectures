package com.example.AopPointcutsAndProxy.controller;


import com.example.AopPointcutsAndProxy.dto.Student;
import com.example.AopPointcutsAndProxy.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService ;


    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student s = studentService.createStudent(student);
        return ResponseEntity.ok(s);
    }

    @GetMapping
    public ResponseEntity<String>dummyMethod(){
        String s = "aditya";//"hello";
        return ResponseEntity.ok(studentService.dummyMethod(s));
    }

}
