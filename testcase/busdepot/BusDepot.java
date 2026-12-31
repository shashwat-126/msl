package com.example.MsLab_Demo.busdepot;

import jakarta.persistence.*;

@Entity
@Table(name = "busdepot")
public class BusDepot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String depotName;
    private String location;
    private Integer totalBuses;
    private String managerName;
    private String contactNumber;

    public BusDepot() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDepotName() { return depotName; }
    public void setDepotName(String depotName) { this.depotName = depotName; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Integer getTotalBuses() { return totalBuses; }
    public void setTotalBuses(Integer totalBuses) { this.totalBuses = totalBuses; }
    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }
    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }
}

//api
{
    "depotName": "Central Bus Depot",
    "location": "Bangalore",
    "totalBuses": 120,
    "managerName": "Rajesh Kumar",
    "contactNumber": "9876543210"
}
