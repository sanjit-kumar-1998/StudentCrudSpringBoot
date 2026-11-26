package com.techcoder.CrudDemoSpringbootApplication.service;

import com.techcoder.CrudDemoSpringbootApplication.entity.Student;
import com.techcoder.CrudDemoSpringbootApplication.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq) {
        studentReq.setDelete(false);
        int rollNo = studentReq.getRollNo();
        int age = studentReq.getAge();
        if(rollNo < 100 || rollNo > 200){
            throw new IllegalArgumentException(
                    "Roll number must be between 101 and 199"
            );
        }
        if(studentRepository.existsByRollNo(rollNo)){
            throw new IllegalArgumentException(
                    "Roll number already exists: " + rollNo
            );
        }
        if(age < 18 || age > 30) {
            throw new IllegalArgumentException(
                    "Age must be between 18 to 30"
            );
        }
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudentById(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndDeleteIsFalse(id);
        if(studentResp.isPresent()){
            return studentResp.get();
        }
        return null;
    }

    public List<Student> getAllStudent() {
        List<Student> students = studentRepository.findByDeleteIsFalse();
        return students;
    }

    public Student updateStudentById(Long id, Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeleteIsFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();
        int oldRollNo = studentToSave.getRollNo();
        int newRollNo = studentReq.getRollNo();
        int age = studentToSave.getAge();
        if(newRollNo < 100 || newRollNo > 200) {
            throw new IllegalArgumentException(
                    "Roll number must be between 101 and 199"
            );
        }
        if(newRollNo != oldRollNo){
            throw new IllegalArgumentException(
                    "Roll Number must be matched"
            );
        }
        if(age < 18 || age > 30) {
            throw new IllegalArgumentException(
                    "Age must be between 18 to 30"
            );
        }

        studentToSave.setName(studentReq.getName());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setDelete(false);

        return studentRepository.save(studentToSave);
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);
        if(!isStudent) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }

    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeleteIsFalse(id);
        if(existingStudent.isEmpty()){
            return false;
        }
        Student deleteStudentSave = existingStudent.get();
        deleteStudentSave.setDelete(true);
        studentRepository.save(deleteStudentSave);
        return true;
    }

    public List<Student> searchByName(String name) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException(
                    "Search name can't be Empty"
            );
        }
        return studentRepository.findByNameStartingWithIgnoreCaseAndDeleteIsFalse(name.trim());
    }
}