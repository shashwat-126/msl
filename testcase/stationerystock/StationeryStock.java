package com.example.MsLab_Demo.stationerystock;

import jakarta.persistence.*;

@Entity
@Table(name = "stationerystock")
public class StationeryStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemName;
    private String category;
    private Integer quantity;
    private Double unitPrice;
    private String supplier;

    public StationeryStock() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }
    public String getSupplier() { return supplier; }
    public void setSupplier(String supplier) { this.supplier = supplier; }
}

//api
{
    "itemName": "Notebook",
    "category": "Paper Products",
    "quantity": 100,
    "unitPrice": 45.50,
    "supplier": "ABC Stationery Suppliers"
}
