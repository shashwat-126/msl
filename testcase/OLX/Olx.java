package com.example.MsLab_Demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Olx {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String adTitle;
    private String category;
    private Double price;
    private String seller;
    private String city;

    public Olx() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAdTitle() { return adTitle; }
    public void setAdTitle(String adTitle) { this.adTitle = adTitle; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getSeller() { return seller; }
    public void setSeller(String seller) { this.seller = seller; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}

//api
{
    "adTitle": "Samsung Galaxy S23",
    "category": "Electronics",
    "price": 45000.00,
    "seller": "Rahul Sharma",
    "city": "Bangalore"
}
