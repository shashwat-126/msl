package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Hospital {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hospitalName;
    private String city;
    private String specialization;
    private Integer bedCount;
    private String phone;

    public Hospital() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Integer getBedCount() { return bedCount; }
    public void setBedCount(Integer bedCount) { this.bedCount = bedCount; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}

//api
http://localhost:8080/api/hospitals
{
  "hospitalName": "Apollo Hospitals",
  "city": "Bengaluru",
  "specialization": "Cardiology",
  "bedCount": 250,
  "phone": "9876543210"
}
