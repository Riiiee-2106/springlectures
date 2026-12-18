package com.example.filters.controller;

import com.example.filters.dto.StudentDto;
import com.example.filters.dto.StudentResponseDto;
import com.example.filters.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    // Constructor Injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody StudentDto student) {

        StudentResponseDto responseDto = studentService.createStudent(student);

        return ResponseEntity.ok(responseDto);
    }
}