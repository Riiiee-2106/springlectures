package org.example;

import org.example.model.Student;
import org.example.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Main {
    public static void main(String[] args) {


        StudentRepository studentRepository = new StudentRepository() ;

        //studentRepository.createUser();

//        studentRepository.updateUser();

//        studentRepository.deleteUser();


//        studentRepository.getUserById();
//
//        studentRepository.createUser(new Student("richa",21,"er.singhricha21@gmail.com"));

        studentRepository.createUser(new Student("ridhima",31,"ridh21@gmail.com"));


    }
}