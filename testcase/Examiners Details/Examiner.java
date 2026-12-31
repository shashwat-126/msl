package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Examiner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String examinerName;
    private String subject;
    private String department;
    private Integer experienceYears;
    private String phone;

    public Examiner() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getExaminerName() { return examinerName; }
    public void setExaminerName(String examinerName) { this.examinerName = examinerName; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Integer getExperienceYears() { return experienceYears; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}

//api
{
    "examinerName": "Dr. Ramesh Kumar",
    "subject": "Computer Science",
    "department": "Computer Science and Engineering",
    "experienceYears": 12,
    "phone": "9876543210"
}
