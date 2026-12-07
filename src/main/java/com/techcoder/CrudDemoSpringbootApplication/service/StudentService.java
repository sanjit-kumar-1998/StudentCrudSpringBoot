package com.techcoder.CrudDemoSpringbootApplication.service;

import com.techcoder.CrudDemoSpringbootApplication.dto.*;
import com.techcoder.CrudDemoSpringbootApplication.entity.Student;
import com.techcoder.CrudDemoSpringbootApplication.exception.DuplicateResourceException;
import com.techcoder.CrudDemoSpringbootApplication.exception.ResourceNotFoundException;
import com.techcoder.CrudDemoSpringbootApplication.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(
            CreateStudentRequestDto studentReqDto) {

        Student student = mapToEntity(studentReqDto);

        if(emailExist(student)) {
            throw new DuplicateResourceException("Student wtih email "+ student.getEmail()
                    + " is already exist");
        }
        Student studentResp = studentRepository.save(student);
        return mapToDto(studentResp);
    }

    public GetStudentResponseDto getStudentById(Long id) {

        Student studentResp = studentRepository
                .findByIdAndDeleteIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " + id +" not found"));
        return mapToGetDto(studentResp);
    }

    public List<GetStudentResponseDto> getAllStudent() {

        List<Student> students =
                studentRepository.findByDeleteIsFalse();

        return students.stream()
                .map(this::mapToGetDto)
                .toList();
    }

    public UpdateStudentResponseDto updateStudentById(
            Long id, UpdateStudentRequestDto studentReq) {

        Student existingStudent = studentRepository
                .findByIdAndDeleteIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " + id +" not found"));

        existingStudent.setName(studentReq.getName());
        existingStudent.setAge(studentReq.getAge());
        existingStudent.setRollNo(studentReq.getRollNo());
        existingStudent.setSubject(studentReq.getSubject());
        existingStudent.setDelete(false);
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(existingStudent);
         return mapToUpdateDto(savedStudent);
    }

    public void deleteStudent(Long id) {

       Student studentToBeDeleted = studentRepository
               .findByIdAndDeleteIsFalse(id)
               .orElseThrow(() ->
                       new ResourceNotFoundException("Student with id " + id +" not found"));
       studentRepository.delete(studentToBeDeleted);
    }

    public void deleteStudentSoftly(Long id) {

        Student deleteStudentSave =
                studentRepository
                        .findByIdAndDeleteIsFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Student with id " + id +" not found"));
        deleteStudentSave.setDelete(true);
        studentRepository.save(deleteStudentSave);
    }

    public List<GetStudentResponseDto> searchByName(String name) {

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException(
                    "Search name can't be Empty"
            );
        }

        String searchName = name.trim();

        List<Student> foundStudentList =
                studentRepository
                        .findByNameStartingWithIgnoreCaseAndDeleteIsFalse(searchName);
        return foundStudentList.stream()
                .map(this::mapToGetDto)
                .toList();
    }

    private Student mapToEntity(CreateStudentRequestDto studentRequestDto) {
        Student student = new Student();

        student.setDelete(false);
        student.setName(studentRequestDto.getName());
        student.setAge(studentRequestDto.getAge());
        student.setRollNo(studentRequestDto.getRollNo());
        student.setEmail(studentRequestDto.getEmail());
        student.setSubject(studentRequestDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        return student;
    }

    private CreateStudentResponseDto mapToDto(Student student) {
        CreateStudentResponseDto studentResponseDto = new CreateStudentResponseDto();

        studentResponseDto.setId(student.getId());
        studentResponseDto.setName(student.getName());
        studentResponseDto.setAge(student.getAge());
        studentResponseDto.setRollNo(student.getRollNo());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setSubject(student.getSubject());
        studentResponseDto.setCreatedAt(student.getCreatedAt());
        studentResponseDto.setUpdatedAt(student.getUpdatedAt());
        studentResponseDto.setMessage("Student information saved successfully in database");

        return studentResponseDto;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student) {
        UpdateStudentResponseDto updateStudent = new UpdateStudentResponseDto();
        updateStudent.setId(student.getId());
        updateStudent.setName(student.getName());
        updateStudent.setAge(student.getAge());
        updateStudent.setRollNo(student.getRollNo());
        updateStudent.setEmail(student.getEmail());
        updateStudent.setSubject(student.getSubject());
        updateStudent.setUpdatedAt(student.getUpdatedAt());
        updateStudent.setMessage("Student information updated successfully");

        return updateStudent;
    }

    private GetStudentResponseDto mapToGetDto(Student student) {
        GetStudentResponseDto studentDetails = new GetStudentResponseDto();

        studentDetails.setId(student.getId());
        studentDetails.setName(student.getName());
        studentDetails.setAge(student.getAge());
        studentDetails.setRollNo(student.getRollNo());
        studentDetails.setEmail(student.getEmail());
        studentDetails.setSubject(student.getSubject());
        studentDetails.setCreatedAt(student.getCreatedAt());
        studentDetails.setUpdatedAt(student.getUpdatedAt());

        return studentDetails;
    }

    private boolean emailExist(Student student) {
         return studentRepository.existsByEmail(student.getEmail());
    }
}