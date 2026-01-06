package com.example.student.service;


import com.example.student.data.User.CreateStudentRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


public interface StudentService {
    ResponseEntity <String> createStudent(CreateStudentRequest createStudentRequest);
    ResponseEntity <String> updateStudent();
    ResponseEntity <String> deleteStudent(String email, String password, String address);
    ResponseEntity <String> getAllStudent();
    ResponseEntity <String> getStudentById(long Id);
}
