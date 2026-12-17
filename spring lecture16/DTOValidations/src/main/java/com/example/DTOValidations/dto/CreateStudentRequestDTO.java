package com.example.DTOValidations.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDTO {


    private Long id;
    @NotBlank(message = "name cannot be blank/null/empty")
    @Size(min = 2,max = 100)
    private String name;

    @NotNull(message = "age cannot be null")
    @Min(value = 18,message = "must be 18 or more")
    private int age;
    @NotBlank(message = "must pass rollNo")
    private Integer rollNo;
    @Email(message = "Email is required")
    private String email;

    private String dob;
    @NotBlank (message = "must pass college")
    private String college;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getCollege() {
        return college;
    }

    public void setCollege(String college) {
        this.college = college;
    }
}
