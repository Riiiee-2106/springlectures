package com.example.springbootCRUDProject.repository;


import com.example.springbootCRUDProject.entity.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    public Student saveStudent(Student studentReq){
        System.out.println("inside student repository");
//        save to DB
        System.out.println("exiting student repository");
        Student s1 = new Student();
        s1.setId(1l);
        s1.setName("Richa");
        s1.setAge(28);
        s1.setEmail("richchic31@gmail.com");
        s1.setRollNo(101);
        s1.setDob("21-06-2004");
        s1.setCollege("iitg");

        return s1;

    }
}
