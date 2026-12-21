package org.example.service;

import org.example.model.Student;
import org.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // CREATE
    public void createUser(Student student) {
        studentRepository.createUser(student);
    }

    // READ ALL
    public List<Student> getAllUsers() {
        return studentRepository.getUsers();
    }

    // READ BY ID
    public Student getUserById(Long id) {
        return studentRepository.getUserById(id);
    }

    // UPDATE
    public void updateUser(Student student) {
        studentRepository.updateUser(student, student.getId());
    }

    // DELETE
    public void deleteUser(Long id) {
        studentRepository.deleteUser(id);
    }
}