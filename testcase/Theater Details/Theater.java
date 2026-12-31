package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Theater {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String theaterName;
    private String city;
    private Integer screens;
    private Integer seatingCapacity;
    private String phone;

    public Theater() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTheaterName() { return theaterName; }
    public void setTheaterName(String theaterName) { this.theaterName = theaterName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Integer getScreens() { return screens; }
    public void setScreens(Integer screens) { this.screens = screens; }

    public Integer getSeatingCapacity() { return seatingCapacity; }
    public void setSeatingCapacity(Integer seatingCapacity) { this.seatingCapacity = seatingCapacity; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}

//api
{
    "theaterName": "PVR Cinemas",
    "city": "Bangalore",
    "screens": 8,
    "seatingCapacity": 1200,
    "phone": "9876543210"
}
