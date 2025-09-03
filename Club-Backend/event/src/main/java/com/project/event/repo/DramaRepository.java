package com.project.event.repo;

import com.project.event.entity.clubs.Drama;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DramaRepository extends JpaRepository<Drama, Long> {
    boolean existsByStudentId(String studentId);
}
