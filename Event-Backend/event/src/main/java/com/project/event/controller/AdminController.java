package com.project.event.controller;


import com.project.event.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
        import org.springframework.http.ResponseEntity;


 // or specify your frontend origin
@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = {"http://127.0.0.1:3002", "http://localhost:8080","*"})
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String adminName,
                                        @RequestParam String password) {
        boolean isValid = adminService.authenticateAdmin(adminName, password);

        if (isValid) {
            return ResponseEntity.ok("success"); // Just return a keyword
        } else {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }
    }


}
