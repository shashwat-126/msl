package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String collegeName;
    private String university;
    private String city;
    private String courses;
    private String principal;

    public College() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCourses() { return courses; }
    public void setCourses(String courses) { this.courses = courses; }

    public String getPrincipal() { return principal; }
    public void setPrincipal(String principal) { this.principal = principal; }
}

//api
{
    "collegeName": "ABC Engineering College",
    "university": "Bangalore University",
    "city": "Bangalore",
    "courses": "BCA, BBA, BTech, MBA",
    "principal": "Dr. Rajesh Kumar"
}
