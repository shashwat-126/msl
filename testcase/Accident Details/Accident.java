package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Accident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String location;
    private String accidentDate;
    private String severity;
    private Integer vehiclesInvolved;

    public Accident() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAccidentDate() { return accidentDate; }
    public void setAccidentDate(String accidentDate) { this.accidentDate = accidentDate; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public Integer getVehiclesInvolved() { return vehiclesInvolved; }
    public void setVehiclesInvolved(Integer vehiclesInvolved) { this.vehiclesInvolved = vehiclesInvolved; }
}

//api
{
    "location": "Silk Board Junction",
    "accidentDate": "2026-01-15",
    "severity": "Moderate",
    "vehiclesInvolved": 2
}
