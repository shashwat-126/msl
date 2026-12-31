package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String airportName;
    private String city;
    private String iataCode;
    private Integer terminals;
    private Integer runways;

    public Airport() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAirportName() { return airportName; }
    public void setAirportName(String airportName) { this.airportName = airportName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getIataCode() { return iataCode; }
    public void setIataCode(String iataCode) { this.iataCode = iataCode; }

    public Integer getTerminals() { return terminals; }
    public void setTerminals(Integer terminals) { this.terminals = terminals; }

    public Integer getRunways() { return runways; }
    public void setRunways(Integer runways) { this.runways = runways; }
}

//api
{
    "airportName": "Kempegowda International Airport",
    "city": "Bangalore",
    "iataCode": "BLR",
    "terminals": 2,
    "runways": 2
}
