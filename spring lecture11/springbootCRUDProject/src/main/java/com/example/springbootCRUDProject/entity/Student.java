package com.example.springbootCRUDProject.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity //spring jpa manages this
public class Student {


    @Id
    private Long Id;
    String name;
    int rollNo;
    String dob;
    int age;
    String college;

    String email;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getDob() {
        return dob;
    }

    public String getName() {
        return name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public int getAge() {
        return age;
    }

    public String getCollege() {
        return college;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
