package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class createStudentRequestDTO {

    //there are more of them to explore

    //in order to use these messages we need to to use exception handling
    @NotBlank(message = "name cannot be empty or null")
    @Size(min = 2, max = 50, message = "student name must be with in the limit")
    private String name;

    @NotNull(message = "age is required")
    @Min(value = 18)
    private Integer age;

    private String email;
    private int rollNo;
    private String subject;

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
