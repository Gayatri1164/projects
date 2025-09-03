package com.project.event.repo;


import com.project.event.entity.clubs.Photography;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotographyRepository  extends JpaRepository<Photography, Long> {
    boolean existsByStudentId(String studentId);
}
