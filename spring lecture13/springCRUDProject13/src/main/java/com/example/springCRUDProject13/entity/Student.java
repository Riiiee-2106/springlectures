package com.example.springCRUDProject13.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {


        @Id
        private Long id;
        String name;
        int age;
        int rollNo;
        String email;
        String dob;
        String college;
        private boolean deleted;

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public int getRollNo() {
            return rollNo;
        }

        public String getEmail() {
            return email;
        }

        public String getDob() {
            return dob;
        }

        public String getCollege() {
            return college;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public void setRollNo(int rollNo) {
            this.rollNo = rollNo;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public void setDob(String dob) {
            this.dob = dob;
        }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setCollege(String college) {
            this.college = college;
        }
    }


