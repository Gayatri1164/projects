package com.project.event.repo;


import com.project.event.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, String> {
    Optional<Student> findByCollegeId(String collegeId);
}
