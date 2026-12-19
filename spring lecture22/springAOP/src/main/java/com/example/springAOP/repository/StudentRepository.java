package com.example.springAOP.repository;

import com.example.springAOP.dto.Student;
import org.springframework.stereotype.Repository;


@Repository
public class StudentRepository {
    public void save(Student student) {
        System.out.println("student saved");
    }
}
