package com.project.event.service;

import com.project.event.entity.clubs.*;

import com.project.event.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClubService {

    @Autowired
    private DanceRepository danceRepository;
    @Autowired
    private DramaRepository dramaRepository;
    @Autowired
    private MusicRepository musicRepository;

    @Autowired
    private ArtsRepository artsRepository;

    @Autowired
    private MagazineRepository magazineRepository;

    @Autowired
    private PhotographyRepository photographyRepository;

    public List<Dance> getDanceMembers() {
        return danceRepository.findAll();
    }

    public List<Drama> getDramaMembers() {
        return dramaRepository.findAll();
    }

    public List<Music> getMusicMembers() {
        return musicRepository.findAll();
    }

    public List<Arts> getArtsMembers() {
        return artsRepository.findAll();
    }

    public List<Magazine> getMagazineMembers() {
        return magazineRepository.findAll();
    }

    public List<Photography> getPhotographyMembers() {
        return photographyRepository.findAll();
    }

    public Dance addDanceMember(Dance d) { return danceRepository.save(d); }
    public Drama addDramaMember(Drama d) { return dramaRepository.save(d); }
    public Music addMusicMember(Music m) { return musicRepository.save(m); }

    public Arts addArtsMember(Arts a) {
        return artsRepository.save(a);
    }

    public Magazine addMagazineMember(Magazine m) {
        return magazineRepository.save(m);
    }

    public Photography addPhotographyMember(Photography p) {
        return photographyRepository.save(p);
    }

    // DRAMA
    public boolean isAlreadyRegistered(String studentId) {
        return dramaRepository.existsByStudentId(studentId);
    }

    public Drama registerStudent(Drama drama) {
        if (isAlreadyRegistered(drama.getStudentId())) {
            throw new IllegalStateException("Student already registered for Drama Club");
        }
        return dramaRepository.save(drama);
    }
    //DANCE
    public boolean isDanceRegistered(String studentId) {
        return danceRepository.existsByStudentId(studentId);
    }

    public Dance registerDance(Dance dance) {
        if (isDanceRegistered(dance.getStudentId())) {
            throw new IllegalStateException("Student already registered");
        }
        return danceRepository.save(dance);
    }
    //ARTS
    public boolean isArtsRegistered(String studentId) {
        return artsRepository.existsByStudentId(studentId);
    }

    public Arts registerArts(Arts arts) {
        if (isArtsRegistered(arts.getStudentId())) {
            throw new IllegalStateException("Student already registered");
        }
        return artsRepository.save(arts);
    }
    //PHOTOGRAPHY


        public boolean isPhotographyRegistered(String studentId) {
            return photographyRepository.existsByStudentId(studentId);
        }

        public Photography registerPhotography(Photography p) {
            if (isPhotographyRegistered(p.getStudentId())) {
                throw new IllegalStateException("Already registered");
            }
            return photographyRepository.save(p);
        }



    //MUSIC
    public boolean isMusicRegistered(String studentId) {
        return musicRepository.existsByStudentId(studentId);
    }

    public Music registerMusic(Music music) {
        if (isMusicRegistered(music.getStudentId())) {
            throw new IllegalStateException("Student already registered");
        }
        return musicRepository.save(music);
    }
    //MAGAZINE
    public boolean isMagazineRegistered(String studentId) {
        return magazineRepository.existsByStudentId(studentId);
    }

    public Magazine registerMagazine(Magazine magazine) {
        if (isMagazineRegistered(magazine.getStudentId())) {
            throw new IllegalStateException("Student already registered");
        }
        return magazineRepository.save(magazine);
    }
}
