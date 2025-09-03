package com.project.event.repo;


import com.project.event.entity.clubs.Magazine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MagazineRepository  extends JpaRepository<Magazine, Long> {
    boolean existsByStudentId(String studentId);
}
