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
            studentReq.setDeleted(false);

            Student studentResp = studentRepository.save(studentReq);
            return studentResp;
        }

        public  Student getStudent(Long id){
            Optional<Student> studentResp = studentRepository.findByIdAndDeletedFalse(id);

            if(studentResp.isPresent()){
                return studentResp.get();
            }
            return null;
        }

        public List<Student> getAllStudent(){
            List<Student>studentList = studentRepository.findByDeletedIsFalse();
            return studentList;

        }

        public Student updateStudent(Long id,Student studentReq ) {
            Optional<Student> existingStudent = studentRepository.findByIdAndDeletedFalse(id);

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

        public Boolean deleteStudent(Long id) {
            Boolean isStudentExists = studentRepository.existsById(id);

            if (!isStudentExists) {
                return false;
            }
            studentRepository.deleteById(id);
            return true;


        }

        public Boolean deleteStudentSoftly(Long id ){
           Optional<Student>existingStudent =  studentRepository.findByIdAndDeletedFalse(id);

            if(existingStudent.isEmpty()) {
                return false;

            }

            Student studentToSave  = existingStudent.get();
            studentToSave.setDeleted(true);
            studentRepository.save(studentToSave);

            return true;


        }
    }

