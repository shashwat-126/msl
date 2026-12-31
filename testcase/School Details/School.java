package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class School {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String schoolName;
    private String board;
    private String address;
    private String principal;
    private Integer studentCount;

    public School() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSchoolName() { return schoolName; }
    public void setSchoolName(String schoolName) { this.schoolName = schoolName; }

    public String getBoard() { return board; }
    public void setBoard(String board) { this.board = board; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPrincipal() { return principal; }
    public void setPrincipal(String principal) { this.principal = principal; }

    public Integer getStudentCount() { return studentCount; }
    public void setStudentCount(Integer studentCount) { this.studentCount = studentCount; }
}

//api
{
    "schoolName": "ABC International School",
    "board": "CBSE",
    "address": "Bangalore, Karnataka",
    "principal": "Ramesh Kumar",
    "studentCount": 1200
}
