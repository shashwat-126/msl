package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Hostel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hostelName;
    private String wardenName;
    private Integer totalRooms;
    private String city;

    public Hostel() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHostelName() { return hostelName; }
    public void setHostelName(String hostelName) { this.hostelName = hostelName; }

    public String getWardenName() { return wardenName; }
    public void setWardenName(String wardenName) { this.wardenName = wardenName; }

    public Integer getTotalRooms() { return totalRooms; }
    public void setTotalRooms(Integer totalRooms) { this.totalRooms = totalRooms; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}

//api
{
    "hostelName": "Vivekananda Hostel",
    "wardenName": "Mr. Kumar",
    "totalRooms": 120,
    "city": "Bangalore"
}
