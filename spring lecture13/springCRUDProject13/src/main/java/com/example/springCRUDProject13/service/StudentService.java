package com.example.springCRUDProject13.service;

import com.example.springCRUDProject13.entity.Student;
import com.example.springCRUDProject13.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


    @Service
    public class StudentService {

        private StudentRepository studentRepository;

        public StudentService(StudentRepository studentRepository){
            this.studentRepository = studentRepository;
        }


        public Student createStudent(Student studentReq){
            Student studentResp = studentRepository.save(studentReq);
            return studentResp;
        }

        public  Student getStudent(Long id){
            Optional<Student> studentResp = studentRepository.findById(id);

            if(studentResp.isPresent()){
                return studentResp.get();
            }
            return null;
        }

        public List<Student> getAllStudent(){
            List<Student>studentList = studentRepository.findAll();
            return studentList;

        }

        public Student updateStudent(Long id,Student studentReq ) {
            Optional<Student> existingStudent = studentRepository.findById(id);

            if (existingStudent.isEmpty()) {
                return null;
            }

            Student studentToSave = existingStudent.get();
            studentToSave.setName(studentReq.getName());
            studentToSave.setRollNo(studentReq.getRollNo());
            studentToSave.setCollege(studentReq.getCollege());
            studentToSave.setAge(studentReq.getAge());
            studentToSave.setDob(studentReq.getDob());
            studentToSave.setEmail(studentReq.getEmail());

            return studentRepository.save(studentToSave);
        }

        public Boolean deleteStudent(Long id){
            Boolean isStudentExists = studentRepository.existsById(id);

            if(!isStudentExists){
                return false;
            }
            studentRepository.deleteById(id);
            return true;





        }

}
