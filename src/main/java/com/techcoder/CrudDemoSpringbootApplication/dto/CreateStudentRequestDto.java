package com.techcoder.CrudDemoSpringbootApplication.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestDto {

    @NotBlank(message = "Name can't be Null/Empty or blank")
    @Size(min = 2, max = 50, message = "Name must be 2 to 50 character long")
    private String name;

    @Min(value = 18, message = "Age must be greater than or equal to 18")
    @NotNull(message = "Age is required")
    private Integer age;

    @NotNull(message = "RollNo is required")
    private Integer rollNo;

    @Email(message = "Student mail must be valid")
    @NotBlank(message = "Student mail can't be blank")
    private String email;

    @NotBlank(message = "Subject is required")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
