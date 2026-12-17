package com.example.GlobalException.service;

import com.example.GlobalException.dto.CreateStudentRequestDTO;
import com.example.GlobalException.dto.CreateStudentResponseDTO;
import com.example.GlobalException.dto.UpdateStudentRequestDTO;
import com.example.GlobalException.dto.UpdateStudentResponseDTO;
import com.example.GlobalException.entity.Student;
import com.example.GlobalException.exception.DuplicateResourceException;
import com.example.GlobalException.exception.ResourceNotFoundException;
import com.example.GlobalException.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public CreateStudentResponseDTO createStudent(CreateStudentRequestDTO studentReqDTO) {
        Student student = mapToEntity(studentReqDTO);

        if (emailExists(student)) {
            throw new DuplicateResourceException("Student with email " + student.getEmail() + " already exists");
        }

        Student studentResp = studentRepository.save(student);

        return mapToDTO(studentResp);
    }

    public CreateStudentResponseDTO getStudent(Long id) {
        Student studentResp = studentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " not found"));

        return mapToDTO(studentResp);

    }

    public List<CreateStudentResponseDTO> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList.stream().map(this::mapToDTO).toList();

    }

    public UpdateStudentResponseDTO updateStudent(Long id, UpdateStudentRequestDTO studentReq) {
        Student existingStudent = studentRepository.findByIdAndDeletedFalse(id).orElseThrow(()->  new ResourceNotFoundException("Student with id " + id + " not found"));





        existingStudent.setName(studentReq.getName());
        existingStudent.setRollNo(studentReq.getRollNo());
        existingStudent.setCollege(studentReq.getCollege());
        existingStudent.setAge(studentReq.getAge());
        existingStudent.setDob(studentReq.getDob());
        existingStudent.setUpdatedAt(LocalDateTime.now());
        existingStudent.setCreatedAt(LocalDateTime.now());


        Student savedStudent = studentRepository.save(existingStudent);

        return mapToUpdateDTO(savedStudent);
    }

    public void deleteStudent(Long id) {
        Student studentToBeDeleted = studentRepository.findById(id).orElseThrow(()->
            new ResourceNotFoundException("Student with id "+id+" not found" ));


        studentRepository.delete(studentToBeDeleted);



    }

    public void deleteStudentSoftly(Long id) {
        Student studentToBeDeleted = studentRepository.findByIdAndDeletedFalse(id).orElseThrow(()->
                new ResourceNotFoundException("Student with id "+id+" not found" ));

        studentToBeDeleted.setDeleted(true);
        studentRepository.delete(studentToBeDeleted);



    }


    private Student mapToEntity(CreateStudentRequestDTO studentReqDTO) {

        Student student = new Student();

        student.setName(studentReqDTO.getName());
        student.setAge(studentReqDTO.getAge());
        student.setCollege(studentReqDTO.getCollege());
        student.setEmail(studentReqDTO.getEmail());
        student.setDob(studentReqDTO.getDob());
        student.setRollNo(studentReqDTO.getRollNo());

        student.setDeleted(false);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        return student;
    }

    private CreateStudentResponseDTO mapToDTO(Student student) {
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

    private UpdateStudentResponseDTO mapToUpdateDTO(Student student) {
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

    private boolean emailExists(Student student) {
        return studentRepository.existsByEmail(student.getEmail());
    }
}

