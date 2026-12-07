package com.techcoder.CrudDemoSpringbootApplication.controller;

import com.techcoder.CrudDemoSpringbootApplication.dto.*;
import com.techcoder.CrudDemoSpringbootApplication.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //Create Student
    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(
            @Valid @RequestBody CreateStudentRequestDto studentReqDto) {

            CreateStudentResponseDto createdStudent =
                    studentService.createStudent(studentReqDto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(createdStudent);
    }

    //Read one Student
    @GetMapping("/{id}")
    public ResponseEntity<GetStudentResponseDto> getStudent(@PathVariable Long id){

       GetStudentResponseDto studentResp = studentService.getStudentById(id);
        return ResponseEntity.ok(studentResp);
    }

    @GetMapping
    public ResponseEntity<List<GetStudentResponseDto>> getAllStudent() {

        List<GetStudentResponseDto> studentList = studentService.getAllStudent();
        return ResponseEntity.status(HttpStatus.OK).body(studentList);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updateStudentById(
            @PathVariable Long id, @RequestBody UpdateStudentRequestDto studentReq) {

            UpdateStudentResponseDto studentResp = studentService.updateStudentById(id, studentReq);
            return ResponseEntity.ok(studentResp);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {

        studentService.deleteStudentSoftly(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<GetStudentResponseDto>> searchByName(
            @RequestParam String name) {

            List<GetStudentResponseDto> students =
                    studentService.searchByName(name);

            return ResponseEntity.status(HttpStatus.OK).body(students);
    }
}