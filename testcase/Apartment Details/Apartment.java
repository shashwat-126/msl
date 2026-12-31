package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Apartment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String apartmentName;
    private String address;
    private Integer flatCount;
    private String builder;
    private Double rent;

    public Apartment() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getApartmentName() { return apartmentName; }
    public void setApartmentName(String apartmentName) { this.apartmentName = apartmentName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getFlatCount() { return flatCount; }
    public void setFlatCount(Integer flatCount) { this.flatCount = flatCount; }

    public String getBuilder() { return builder; }
    public void setBuilder(String builder) { this.builder = builder; }

    public Double getRent() { return rent; }
    public void setRent(Double rent) { this.rent = rent; }
}

//api
{
    "apartmentName": "Green Valley Apartments",
    "address": "Whitefield, Bangalore",
    "flatCount": 120,
    "builder": "ABC Builders",
    "rent": 18000.00
}
