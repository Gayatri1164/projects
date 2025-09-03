package com.project.event.entity;

import jakarta.persistence.*;

@Entity

@Table(name = "clubs", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"clubName", "studentId"})
})
public class Club {

    // ✅ Auto-generated primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String studentId;

    @Column(name = "club_name")
    private String clubName;

    @Column(nullable = false)
    private String studentName;

    @Column(nullable = false)
    private String studentGmail;

    @Column(nullable = false)
    private String contactNo;

    @Column(nullable = false)
    private int year;

    @Column(nullable = false)
    private String departmentName;

    // ✅ No-arg constructor (required by JPA)
    public Club() {}

    // ✅ All-args constructor (excluding auto id)
    public Club(String studentId, String clubName, String studentName,
                String studentGmail, String contactNo, int year,
                String departmentName) {
        this.studentId = studentId;
        this.clubName = clubName;
        this.studentName = studentName;
        this.studentGmail = studentGmail;
        this.contactNo = contactNo;
        this.year = year;
        this.departmentName = departmentName;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getClubName() { return clubName; }
    public void setClubName(String clubName) { this.clubName = clubName; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentGmail() { return studentGmail; }
    public void setStudentGmail(String studentGmail) { this.studentGmail = studentGmail; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
}
