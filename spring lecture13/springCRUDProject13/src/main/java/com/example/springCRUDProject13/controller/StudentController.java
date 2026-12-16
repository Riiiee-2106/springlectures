package com.example.springCRUDProject13.controller;

import com.example.springCRUDProject13.entity.Student;
import com.example.springCRUDProject13.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create Student
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        Student createdStudent = studentService.createStudent(student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    // Read One Student
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(
            @PathVariable("id") Long id) {

        Student studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    // Read All Students
    @GetMapping("/get/all")
    public ResponseEntity<List<Student>> getAllStudent() {

        List<Student> studentListResp = studentService.getAllStudent();

        if (studentListResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentListResp);
    }

    // Update Student
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable("id") Long id,
            @RequestBody Student studentReq) {

        Student studentResp =
                studentService.updateStudent(id, studentReq);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    // Hard Delete
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteStudent(
            @PathVariable("id") Long id) {

        Boolean isDeleted =
                studentService.deleteStudent(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(isDeleted);
    }

    // Soft Delete
    @PatchMapping("/delete-softly/{id}")
    public ResponseEntity<Boolean> deleteStudentSoftly(
            @PathVariable("id") Long id) {

        Boolean isDeleted =
                studentService.deleteStudentSoftly(id);

        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(isDeleted);
    }
}