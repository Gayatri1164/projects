package com.project.event.service;


import com.project.event.entity.Student;
import com.project.event.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public boolean authenticateStudent(String collegeId, String password) {
        Optional<Student> studentOpt = studentRepository.findByCollegeId(collegeId);

        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            return student.getPassword().equals(password); // use BCrypt in real apps
        }
        return false;
    }

}
