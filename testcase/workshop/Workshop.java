package com.example.MsLab_Demo.workshop;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "workshop")
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String instructor;
    private String venue;
    private LocalDate workshopDate;
    private Integer capacity;
    private Double fee;

    public Workshop() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }
    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
    public LocalDate getWorkshopDate() { return workshopDate; }
    public void setWorkshopDate(LocalDate workshopDate) { this.workshopDate = workshopDate; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Double getFee() { return fee; }
    public void setFee(Double fee) { this.fee = fee; }
}

//api
{
    "title": "Java Full Stack Development",
    "instructor": "Rahul Sharma",
    "venue": "Bangalore Training Center",
    "workshopDate": "2026-12-20",
    "capacity": 50,
    "fee": 2500.00
}
