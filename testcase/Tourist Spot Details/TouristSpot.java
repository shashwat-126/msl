package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TouristSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String spotName;
    private String district;
    private String state;
    private Double ticketPrice;
    private String openingHours;

    public TouristSpot() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSpotName() { return spotName; }
    public void setSpotName(String spotName) { this.spotName = spotName; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public Double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(Double ticketPrice) { this.ticketPrice = ticketPrice; }

    public String getOpeningHours() { return openingHours; }
    public void setOpeningHours(String openingHours) { this.openingHours = openingHours; }
}

//api
{
    "spotName": "Mysore Palace",
    "district": "Mysore",
    "state": "Karnataka",
    "ticketPrice": 100.00,
    "openingHours": "10:00 AM - 5:30 PM"
}
