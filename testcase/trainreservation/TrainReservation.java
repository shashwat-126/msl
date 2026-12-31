package com.example.MsLab_Demo.trainreservation;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "trainreservation")
public class TrainReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String passengerName;
    private String trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private LocalDate journeyDate;
    private String seatNumber;
    private Double fare;
    private String status;

    public TrainReservation() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public String getTrainNumber() { return trainNumber; }
    public void setTrainNumber(String trainNumber) { this.trainNumber = trainNumber; }
    public String getTrainName() { return trainName; }
    public void setTrainName(String trainName) { this.trainName = trainName; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public LocalDate getJourneyDate() { return journeyDate; }
    public void setJourneyDate(LocalDate journeyDate) { this.journeyDate = journeyDate; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public Double getFare() { return fare; }
    public void setFare(Double fare) { this.fare = fare; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

//api
{
    "passengerName": "Rahul Sharma",
    "trainNumber": "12627",
    "trainName": "Karnataka Express",
    "source": "Bangalore",
    "destination": "New Delhi",
    "journeyDate": "2026-12-20",
    "seatNumber": "S2-45",
    "fare": 1250.00,
    "status": "CONFIRMED"
}
