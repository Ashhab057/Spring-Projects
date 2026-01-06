package com.example.student.service.impl;

import com.example.student.data.User.CreateStudentRequest;
import com.example.student.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Override
    public ResponseEntity<String> createStudent(CreateStudentRequest createStudentRequest) {

        return new ResponseEntity<>("Student created successfully",HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<String> updateStudent() {

        return ResponseEntity.ok("Student updated successfully");
    }

    @Override
    public ResponseEntity<String> deleteStudent(String email, String password, String address) {

        return ResponseEntity.ok("Student deleted successfully");
    }

    @Override
    public ResponseEntity<String> getAllStudent() {

        return ResponseEntity.ok("All student fetched");
    }

    @Override
    public ResponseEntity<String> getStudentById(long id) {

        return ResponseEntity.ok("Student fetchecd with ID: " +id);
    }
}
