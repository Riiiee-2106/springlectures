package com.example.TypeOfProxies.controller;

import com.example.TypeOfProxies.service.StudentService;
import com.example.TypeOfProxies.dto.Student;
import com.example.TypeOfProxies.service.StudentServiceInterface;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/students")
public class StudentController {


//    private StudentService studentService;

    private StudentServiceInterface studentService;

    public StudentController(StudentServiceInterface studentService){
        this.studentService = studentService;
    }


    @PostMapping
    public ResponseEntity<Student>createStudent(@RequestBody Student student){
        Student s = studentService.createStudent(student);
        return ResponseEntity.ok(s);
    }

    @GetMapping
    public ResponseEntity<String> getStudent(){
        String s = "All Student data";
     return ResponseEntity.ok(studentService.getStudent(s));
    }
}
