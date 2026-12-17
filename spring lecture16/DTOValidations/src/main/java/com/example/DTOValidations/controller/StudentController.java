package com.example.DTOValidations.controller;

import com.example.DTOValidations.dto.CreateStudentRequestDTO;
import com.example.DTOValidations.dto.CreateStudentResponseDTO;
import com.example.DTOValidations.dto.UpdateStudentRequestDTO;
import com.example.DTOValidations.dto.UpdateStudentResponseDTO;
import com.example.DTOValidations.entity.Student;
import com.example.DTOValidations.service.StudentService;
import jakarta.validation.Valid;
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
    public ResponseEntity<CreateStudentResponseDTO> createStudent(@Valid @RequestBody CreateStudentRequestDTO studentRequestDTO) {

        CreateStudentResponseDTO createdStudent = studentService.createStudent(studentRequestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED).body(createdStudent);
    }

    // Read One Student
    @GetMapping("/get/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent(
            @PathVariable("id") Long id) {

        CreateStudentResponseDTO studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    // Read All Students
    @GetMapping("/get/all")
    public ResponseEntity<List<CreateStudentResponseDTO>> getAllStudent() {

        List<CreateStudentResponseDTO> studentListResp = studentService.getAllStudent();

        if (studentListResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentListResp);
    }

    // Update Student
    @PutMapping("/update/{id}")
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(
            @PathVariable("id") Long id,
           @Valid @RequestBody UpdateStudentRequestDTO studentReq) {

        UpdateStudentResponseDTO studentResp =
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