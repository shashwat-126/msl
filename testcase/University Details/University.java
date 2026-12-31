package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class University {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String universityName;
    private String city;
    private String chancellor;
    private Integer establishedYear;
    private Integer collegesAffiliated;

    public University() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUniversityName() { return universityName; }
    public void setUniversityName(String universityName) { this.universityName = universityName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getChancellor() { return chancellor; }
    public void setChancellor(String chancellor) { this.chancellor = chancellor; }

    public Integer getEstablishedYear() { return establishedYear; }
    public void setEstablishedYear(Integer establishedYear) { this.establishedYear = establishedYear; }

    public Integer getCollegesAffiliated() { return collegesAffiliated; }
    public void setCollegesAffiliated(Integer collegesAffiliated) { this.collegesAffiliated = collegesAffiliated; }
}

//api
{
    "universityName": "Bangalore University",
    "city": "Bangalore",
    "chancellor": "Dr. Jayakara S. M. S.",
    "establishedYear": 1964,
    "collegesAffiliated": 700
}
