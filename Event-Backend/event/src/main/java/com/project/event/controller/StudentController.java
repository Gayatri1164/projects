package com.project.event.controller;


import com.project.event.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = {"http://127.0.0.1:3002", "http://localhost:8080","*"})
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String collegeId,
                                        @RequestParam String password) {
        boolean isValid = studentService.authenticateStudent(collegeId, password);

        if (isValid) {
            return ResponseEntity.ok("success");
        } else {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }
    }
}
