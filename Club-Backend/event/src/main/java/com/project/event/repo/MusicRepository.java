package com.project.event.repo;

import com.project.event.entity.clubs.Music;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicRepository extends JpaRepository<Music, Long> {
    boolean existsByStudentId(String studentId);
}
