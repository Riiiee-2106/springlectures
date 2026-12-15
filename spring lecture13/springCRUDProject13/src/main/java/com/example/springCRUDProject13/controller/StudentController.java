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


        private StudentService studentService;


        public StudentController(StudentService studentService){
            this.studentService = studentService;
        }


        @PostMapping("/create")
        public ResponseEntity<Student> createStudent(@RequestBody Student student){

            Student createdStudent = studentService.createStudent(student);

            return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
        }


        //    read one student
        @GetMapping("/get/{id}")
        public ResponseEntity<Student>getStudent(@PathVariable Long id){
            Student studentResp = studentService.getStudent(id);


            if(studentResp == null){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(studentResp);
        }


        //    read all student
        @GetMapping("/get/All")
        public ResponseEntity<List<Student>>getAllStudent(){
            List<Student> studentListResp = studentService.getAllStudent();


            if(studentListResp == null){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(studentListResp);
        }


        @PutMapping("/update/{id}")
        public ResponseEntity<Student>updateStudent(@PathVariable Long id,@RequestBody Student studentReq){
            Student studentResp = studentService.updateStudent(id,studentReq);


            if(studentResp == null){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(studentResp);
        }


        @DeleteMapping("/delete/{id}")
        public ResponseEntity<Boolean> deleteStudent(@PathVariable Long id){
            Boolean isDeleted =  studentService.deleteStudent(id);

            if(!isDeleted){
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(isDeleted);

            //we generally use soft delete

        }

    }


