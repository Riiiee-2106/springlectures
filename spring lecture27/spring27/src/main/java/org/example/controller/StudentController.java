package org.example.controller;

import org.example.model.Student;
import org.example.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class StudentController {

    private final StudentService studentService;

    // Constructor Injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE STUDENT
    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody Student student) {
        studentService.createUser(student);
        return ResponseEntity.ok("Done");
    }

    // GET ALL STUDENTS
    @GetMapping
    public ResponseEntity<List<Student>> getAllUsers() {
        List<Student> students = studentService.getAllUsers();
        return ResponseEntity.ok(students);
    }

    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getUserById(@PathVariable Long id) {
        Student student = studentService.getUserById(id);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(student);
    }

    // UPDATE STUDENT
    @PutMapping
    public ResponseEntity<String> updateUser(@RequestBody Student student) {
        studentService.updateUser(student);
        return ResponseEntity.ok("Done");
    }

    // DELETE STUDENT
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        studentService.deleteUser(id);
        return ResponseEntity.ok("Done");
    }
}