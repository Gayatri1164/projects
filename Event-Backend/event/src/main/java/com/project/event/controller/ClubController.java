package com.project.event.controller;


import com.project.event.entity.Club;
import com.project.event.entity.clubs.*;
import com.project.event.service.ClubService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clubs")
@CrossOrigin(origins = {"http://127.0.0.1:3002", "http://localhost:8080","*"})


public class ClubController {


    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }


    // GET endpoints
    @GetMapping("/get-dance")
    public ResponseEntity<?> getDanceMembers() {
        try {
            List<Dance> members = clubService.getDanceMembers();
            return ResponseEntity.ok(members);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage());
        }
    }


    @GetMapping("/get-drama")
    public List<Drama> getDramaMembers() {
        return clubService.getDramaMembers();
    }

    @GetMapping("/get-arts")
    public List<Arts> getArtsMembers() {
        return clubService.getArtsMembers();
    }

    @GetMapping("/get-magazine")
    public List<Magazine> getMagazineMembers() {
        return clubService.getMagazineMembers();
    }

    @GetMapping("/get-photography")
    public List<Photography> getPhotographyMembers() {
        return clubService.getPhotographyMembers();
    }

    @GetMapping("/get-music")
    public List<Music> getMusicMembers() {
        return clubService.getMusicMembers();
    }

    // POST endpoints


    @PostMapping("/add-drama")
    public Drama addDrama(@RequestBody Drama d) {
        return clubService.addDramaMember(d);
    }

    @PostMapping("/add-music")
    public Music addMusic(@RequestBody Music m) {
        return clubService.addMusicMember(m);
    }

    @PostMapping("/add-arts")
    public Arts addArts(@RequestBody Arts d) {
        return clubService.addArtsMember(d);
    }

    @PostMapping("/add-magazine")
    public Magazine addMagazine(@RequestBody Magazine d) {
        return clubService.addMagazineMember(d);
    }

    @PostMapping("/add-photography")
    public Photography addPhotography(@RequestBody Photography m) {
        return clubService.addPhotographyMember(m);
    }


    //DRAMA
    @GetMapping("/exists")
    public ResponseEntity<Boolean> checkRegistration(@RequestParam String studentId) {
        boolean exists = clubService.isAlreadyRegistered(studentId);
        return ResponseEntity.ok(exists);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Drama drama) {
        try {
            Drama saved = clubService.registerStudent(drama);
            return ResponseEntity.ok(saved);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Student already registered");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid registration data");
        }
    }

    //DANCE
    @GetMapping("/exists-dance")
    public ResponseEntity<Boolean> checkDance(@RequestParam String studentId) {
        return ResponseEntity.ok(clubService.isDanceRegistered(studentId));
    }

    @PostMapping("/register-dance")
    public ResponseEntity<?> registerDance(@RequestBody Dance dance) {
        try {
            Dance saved = clubService.registerDance(dance);
            return ResponseEntity.ok(saved);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Student already registered");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid registration data");
        }
    }

    //ARTS
    @GetMapping("/exists-arts")
    public ResponseEntity<Boolean> checkArts(@RequestParam String studentId) {
        return ResponseEntity.ok(clubService.isArtsRegistered(studentId));
    }

    @PostMapping("/register-arts")
    public ResponseEntity<?> registerArts(@RequestBody Arts arts) {
        try {
            Arts saved = clubService.registerArts(arts);
            return ResponseEntity.ok(saved);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Student already registered");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid registration data");


        }
    }
    //PHOTOGRAPHY
    @GetMapping("/exists-photography")
    public ResponseEntity<Boolean> checkPhotography(@RequestParam String studentId) {
        return ResponseEntity.ok(clubService.isPhotographyRegistered(studentId));
    }

    @PostMapping("/register-photography")
    public ResponseEntity<?> registerPhotography(@RequestBody Photography p) {
        try {
            Photography saved = clubService.registerPhotography(p);
            return ResponseEntity.ok(saved);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Already registered");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid data");
        }
    }
    //MUSIC
    @GetMapping("/exists-music")
    public ResponseEntity<Boolean> checkMusic(@RequestParam String studentId) {
        return ResponseEntity.ok(clubService.isMusicRegistered(studentId));
    }

    @PostMapping("/register-music")
    public ResponseEntity<?> registerMusic(@RequestBody Music music) {
        try {
            Music saved = clubService.registerMusic(music);
            return ResponseEntity.ok(saved);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Student already registered");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid registration data");
        }
    }
    //MAGAZINE
    @GetMapping("/exists-magazine")
    public ResponseEntity<Boolean> checkMagazine(@RequestParam String studentId) {
        return ResponseEntity.ok(clubService.isMagazineRegistered(studentId));
    }

    @PostMapping("/register-magazine")
    public ResponseEntity<?> registerMagazine(@RequestBody Magazine magazine) {
        try {
            Magazine saved = clubService.registerMagazine(magazine);
            return ResponseEntity.ok(saved);
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Student already registered");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid registration data");
        }
    }


}