package com.example.student.data.User;


import lombok.Data;

@Data
public class CreateStudentRequest {
    private String name;
    private String email;
    private String mobile;
    private String password;
    private String address;

}
