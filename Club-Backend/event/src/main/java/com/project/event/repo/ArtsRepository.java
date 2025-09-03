package com.project.event.repo;

import com.project.event.entity.clubs.Arts;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtsRepository  extends JpaRepository<Arts, Long> {
    boolean existsByStudentId(String studentId);
}
