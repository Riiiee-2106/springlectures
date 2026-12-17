package com.example.DTOValidations.service;

import com.example.DTOValidations.dto.CreateStudentRequestDTO;
import com.example.DTOValidations.dto.CreateStudentResponseDTO;
import com.example.DTOValidations.dto.UpdateStudentRequestDTO;
import com.example.DTOValidations.dto.UpdateStudentResponseDTO;
import com.example.DTOValidations.entity.Student;
import com.example.DTOValidations.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }


    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO studentReqDTO){
            Student student = mapToEntity(studentReqDTO);

            student.setCreatedAt(LocalDateTime.now());
            student.setUpdatedAt(LocalDateTime.now());

            Student studentResp = studentRepository.save(student);

            return mapToDTO(studentResp);
    }

    public  CreateStudentResponseDTO getStudent(Long id){
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedFalse(id);

        if(studentResp.isPresent()){
            return mapToDTO(studentResp.get());
        }
        return null;
    }

    public List<CreateStudentResponseDTO> getAllStudent(){
        List<Student>studentList = studentRepository.findByDeletedIsFalse();

      return studentList.stream().map(this::mapToDTO).toList();

    }

    public UpdateStudentResponseDTO updateStudent(Long id, UpdateStudentRequestDTO studentReq ) {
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
        studentToSave.setUpdatedAt(LocalDateTime.now());
        studentToSave.setCreatedAt(LocalDateTime.now());


        Student savedStudent =studentRepository.save(studentToSave);

        return mapToUpdateDTO(savedStudent);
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



    private Student mapToEntity(CreateStudentRequestDTO studentReqDTO){

        Student student = new Student();

        student.setName(studentReqDTO.getName());
        student.setAge(studentReqDTO.getAge());
        student.setCollege(studentReqDTO.getCollege());
        student.setEmail(studentReqDTO.getEmail());
        student.setDob(studentReqDTO.getDob());
        student.setRollNo(studentReqDTO.getRollNo());

        student.setDeleted(false);
        return student;
    }

    private CreateStudentResponseDTO mapToDTO(Student student){
        CreateStudentResponseDTO responseDTO = new CreateStudentResponseDTO();
        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setCollege(student.getCollege());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setDob(student.getDob());
        responseDTO.setRollNo(student.getRollNo());

        responseDTO.setMessage("Student saved successfully");
        responseDTO.setCreatedAt(student.getCreatedAt());
        responseDTO.setUpdatedAt(student.getUpdatedAt());
        return responseDTO;
    }

    private UpdateStudentResponseDTO mapToUpdateDTO(Student student){
        UpdateStudentResponseDTO responseDTO = new UpdateStudentResponseDTO();

        responseDTO.setId(student.getId());
        responseDTO.setName(student.getName());
        responseDTO.setAge(student.getAge());
        responseDTO.setCollege(student.getCollege());
        responseDTO.setEmail(student.getEmail());
        responseDTO.setDob(student.getDob());
        responseDTO.setRollNo(student.getRollNo());

        responseDTO.setMessage("Student updated successfully");
        responseDTO.setUpdatedAt(student.getUpdatedAt());
        return responseDTO;

    }
}

