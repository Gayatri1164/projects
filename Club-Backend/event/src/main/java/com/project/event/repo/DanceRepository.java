package com.project.event.repo;

import com.project.event.entity.clubs.Dance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DanceRepository extends JpaRepository<Dance, Long> {

        boolean existsByStudentId(String studentId);
}

