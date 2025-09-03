package com.project.event.entity.clubs;

import jakarta.persistence.*;


@Entity
@Table(name = "Photography")
public class Photography {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private String studentId;
    private int year;
    private String department;
    private String gmail;
    private String contactNo;

    // Getters and setters

    public Photography(String studentName, String studentId, int year, String department, String gmail, String contactNo) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.year = year;
        this.department = department;
        this.gmail = gmail;
        this.contactNo = contactNo;
    }

    public Photography() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }
}