package org.example.repository;

import org.example.model.Student;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.List;

@Repository
public class StudentRepository {

    private JdbcTemplate jdbcTemplate;

    private RowMapper<Student> rowMapper = new BeanPropertyRowMapper<>(Student.class);

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    // CREATE STUDENT
    public void createUser(Student student) {

        String sql = """
                INSERT INTO students(name,email,age)
                VALUES(?,?,?)
                """;

        int rowAffected = jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getAge()
        );

        if (rowAffected == 1) {
            System.out.println("create student successful");
        } else {
            System.out.println("create student failed");
        }
    }


    // UPDATE STUDENT
    public void updateUser(Student student, Long id) {

        String sql = """
                UPDATE students
                SET name = ?,
                    email = ?,
                    age = ?
                WHERE id = ?
                """;

        int rowAffected = jdbcTemplate.update(
                sql,
                student.getName(),
                student.getEmail(),
                student.getAge(),
                id
        );

        if (rowAffected == 1) {
            System.out.println("update operation successful");
        } else {
            System.out.println("updation failed");
        }
    }


    // DELETE STUDENT
    public void deleteUser(Long id) {

//        try {
            String sql = """
                    DELETE FROM students WHERE id = ?
                    """;

            int rowAffected = jdbcTemplate.update(sql, id);

            if (rowAffected == 1) {
                System.out.println("delete operation successful");
            } else {
                System.out.println("deletion failed");
            }
        }
//        catch(DuplicateKeyException de){
//            throw new EmailAlreadyExistException("email exists");
//        }



    // GET STUDENT BY ID
    public Student getUserById(Long id) {

        String sql = """
                SELECT id, name, email, age
                FROM students
                WHERE id = ?
                """;

        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    rowMapper,
                    id
            );

        } catch (EmptyResultDataAccessException e) {

            System.out.println("Student not found with id: " + id);

            return null;
        }
    }


    // GET ALL STUDENTS
    public List<Student> getUsers() {

        String sql = """
                SELECT id, name, email, age
                FROM students
                """;

        List<Student> students = jdbcTemplate.query(
                sql,
                rowMapper
        );

        return students;
    }


    // OLD JDBC CODE (PRESERVED)
    //
    // public void completeCRUD(){
    //     {
    //
    //         try {
    //             Connection connection = DriverManager.getConnection(url, username, password);
    //
    //             Statement statement = connection.createStatement();
    //
    //             String sql = "SELECT id,name,age,email " + "FROM Students where id = 2";
    //
    //             boolean result = statement.execute(sql);
    //
    //             if(result){
    //                 ResultSet resultSet = statement.getResultSet();
    //             }
    //             else{
    //                 int rowAffected = statement.getUpdateCount();
    //             }
    //
    //


    // RESULT SET TO STUDENT OBJECT
    private Student mapRow(ResultSet resultSet) throws SQLException {

        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setName(resultSet.getString("name"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));

        return student;
    }
}