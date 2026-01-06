package com.example.student.controller;

import com.example.student.data.User.CreateStudentRequest;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("student/v1/student")
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody CreateStudentRequest createStudentRequest){
        System.out.println("this is StudentController --> addStudent()");
        ResponseEntity<String> response = studentService.createStudent(createStudentRequest);
        return response;
    }

    @PutMapping
    public ResponseEntity<String> updateStudent(){
        System.out.println("This is StudentController --> updateStudent");
        ResponseEntity<String> response = studentService.updateStudent();
        return  response;
    }

    @DeleteMapping
    public ResponseEntity<String> deleteStudent(String email, String mobile, String password){
        System.out.println("This is StudentController --> deleteStudent()");
        ResponseEntity<String> response = studentService.deleteStudent(email, mobile, password);
        return  response;
    }

    @GetMapping
    ResponseEntity<String> getAllUsers(){
        System.out.println("This is UserController --> getAllUsers()");
        ResponseEntity<String> response = studentService.getAllStudent();
        return  response;
    }

    @GetMapping("/{userId}")
    ResponseEntity<String> getUserById(@PathVariable Long userId){
        System.out.println("This is StudentController --> getUserById()");
        ResponseEntity<String> response = studentService.getStudentById(userId);
        return response;
    }
}
