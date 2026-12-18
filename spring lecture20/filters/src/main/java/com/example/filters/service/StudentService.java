package com.example.filters.service;

import com.example.filters.dto.StudentDto;
import com.example.filters.dto.StudentResponseDto;
import org.springframework.stereotype.Service;


@Service
public class StudentService {

    public StudentResponseDto createStudent(StudentDto student) {
//        System.out.println("student created");
//        System.out.println(student.getName());
//        System.out.println(student.getEmail());

        StudentResponseDto responseDto = new StudentResponseDto();
        responseDto.setName(student.getName());
        responseDto.setMessage("Student is saved successfully");

        return responseDto;
    }
}
