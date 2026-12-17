package com.example.GlobalException.controller;

import com.example.GlobalException.dto.CreateStudentRequestDTO;
import com.example.GlobalException.dto.CreateStudentResponseDTO;
import com.example.GlobalException.dto.UpdateStudentRequestDTO;
import com.example.GlobalException.dto.UpdateStudentResponseDTO;
import com.example.GlobalException.service.StudentService;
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
    @PostMapping
    public ResponseEntity<CreateStudentResponseDTO> createStudent(@Valid @RequestBody CreateStudentRequestDTO studentRequestDTO) {

        CreateStudentResponseDTO createdStudent = studentService.createStudent(studentRequestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED).body(createdStudent);
    }

    // Read One Student
    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent(
            @PathVariable("id") Long id) {

        CreateStudentResponseDTO studentResp = studentService.getStudent(id);

        if (studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }

    // Read All Students
    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDTO>> getAllStudent() {

        List<CreateStudentResponseDTO> studentListResp = studentService.getAllStudent();


        return ResponseEntity.ok(studentListResp);
    }

    // Update Student
    @PutMapping
    public ResponseEntity<UpdateStudentResponseDTO> updateStudent(
            @PathVariable("id") Long id,
           @Valid @RequestBody UpdateStudentRequestDTO studentReq) {

        UpdateStudentResponseDTO studentResp =
                studentService.updateStudent(id, studentReq);



        return ResponseEntity.ok(studentResp);
    }

    // Hard Delete
    @DeleteMapping
    public ResponseEntity<String> deleteStudent(
            @PathVariable("id") Long id) {


                studentService.deleteStudent(id);



        return ResponseEntity.noContent().build();
    }

    // Soft Delete
    @PatchMapping("/delete-softly")
    public ResponseEntity<String> deleteStudentSoftly(
            @PathVariable("id") Long id) {


                studentService.deleteStudentSoftly(id);



        return  ResponseEntity.noContent().build();
    }
}