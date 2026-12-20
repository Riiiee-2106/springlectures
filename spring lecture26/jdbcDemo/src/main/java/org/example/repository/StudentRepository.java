package org.example.repository;

import org.example.model.Student;

import javax.xml.transform.Result;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class StudentRepository {
    // Database credentials
    private static String url;
    private static String username;
    private static String password;

    static {
        Properties properties = new Properties();

        try (InputStream input = StudentRepository.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (input == null) {
                throw new RuntimeException("application.properties not found");
            }

            properties.load(input);

            url = properties.getProperty("db.url");
            username = properties.getProperty("db.username");
            password = properties.getProperty("db.password");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void createUser(Student student) {


//            Statement statement = connection.createStatement();


//            String sql = "Insert INTO students(name,email,age)" +
//                    "VALUES('Aditya','adi@gmail.com',28)";
//            int result = statement.executeUpdate(sql);

//            String sql = """
//        INSERT INTO students(name,email,age)
//        VALUES ('%s','%s',%d)
//        """.formatted(
//                    student.getName(),
//                    student.getEmail(),
//                    student.getAge()
//            );


        String sql = """
                INSERT INTO students(name,email,age)
                VALUES(?,?,?)
                """;


        try (Connection connection = DriverManager.getConnection(url, username, password);


             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {


            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());

//            System.out.println("database connected successfully");


            int rowAffected = preparedStatement.executeUpdate();

            if (rowAffected == 1) {
                System.out.println("create student successful");
            } else {
                System.out.println("create student failed");
            }
        }
//            if (result == 1) {
//                System.out.println("create operation successful");
//            } else {
//                System.out.println("creation failed");
//            }
        catch (SQLException e) {
            System.out.println("database connection failed");
            e.printStackTrace();
        }
//            finally{
//            try{
//                preparedStatement.close();
//
//        } catch (SQLException e) {
//            System.out.println("database connection failed ");
//            e.printStackTrace();
//
//        } finally {
//            try {
//                connection.close();
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
//    }


    }

    public void updateUser(Student student, Long id) {

        String sql = """
            UPDATE students
            SET name = ?,
                email = ?,
                age = ?
            WHERE id = ?
            """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            int rowAffected = preparedStatement.executeUpdate();

            if (rowAffected == 1) {
                System.out.println("update operation successful");
            } else {
                System.out.println("updation failed");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }


    public void deleteUser(Long id) {

        String sql = """
            DELETE FROM students WHERE id = ?
            """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(1, id);

            int rowAffected = preparedStatement.executeUpdate();

            if (rowAffected == 1) {
                System.out.println("delete operation successful");
            } else {
                System.out.println("deletion failed");
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }

    public void getUserById(Long id) {

        String sql = """
            SELECT id, name, email, age
            FROM students
            WHERE id = ?
            """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            preparedStatement.setLong(1, id);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                if (resultSet.next()) {

                    Student student = mapRow(resultSet);

                    System.out.println(student);

                } else {
                    System.out.println("Student not found");
                }
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }



    public void getUsers() {

        String sql = """
            SELECT id, name, email, age
            FROM students
            """;

        try (
                Connection connection = DriverManager.getConnection(url, username, password);
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                List<Student> studentList = new ArrayList<>();

                while (resultSet.next()) {

                    Student student = mapRow(resultSet);

                    studentList.add(student);
                }

                studentList.forEach(System.out::println);
            }

        } catch (SQLException e) {
            System.out.println("Database operation failed");
            e.printStackTrace();
        }
    }

            public void completeCRUD(){
                {

                    try {
                        Connection connection = DriverManager.getConnection(url, username, password);

                        Statement statement = connection.createStatement();

                        String sql = "SELECT id,name,age,email " + "FROM Students where id = 2";

                        boolean result = statement.execute(sql);

                        if(result){
                            ResultSet resultSet = statement.getResultSet();
                        }
                        else{
                            int rowAffected = statement.getUpdateCount();
                        }




                        connection.close();
                    } catch (SQLException e) {
                        System.out.println("database connection failed ");
                        e.printStackTrace();

                    }
                }

            }


            private Student mapRow(ResultSet resultSet)throws SQLException{
                Student student = new Student();

                student.setId(resultSet.getLong("id"));
                student.setName(resultSet.getString("name"));
                student.setEmail(resultSet.getString("email"));
                student.setAge(resultSet.getInt("age"));

                return student;


        }
    }
