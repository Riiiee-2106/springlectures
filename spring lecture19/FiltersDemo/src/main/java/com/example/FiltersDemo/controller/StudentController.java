package com.example.FiltersDemo.controller;


import com.example.FiltersDemo.dto.StudentDto;
import com.example.FiltersDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody StudentDto student){

        studentService.createStudent(student);
        return ResponseEntity.ok("Done!");

    }

}
