package com.example.MsLab_Demo.stockverification;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "stockverification")
public class StockVerification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String itemName;
    private Integer systemQuantity;
    private Integer physicalQuantity;
    private String verifiedBy;
    private LocalDate verificationDate;
    private String remarks;

    public StockVerification() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }
    public Integer getSystemQuantity() { return systemQuantity; }
    public void setSystemQuantity(Integer systemQuantity) { this.systemQuantity = systemQuantity; }
    public Integer getPhysicalQuantity() { return physicalQuantity; }
    public void setPhysicalQuantity(Integer physicalQuantity) { this.physicalQuantity = physicalQuantity; }
    public String getVerifiedBy() { return verifiedBy; }
    public void setVerifiedBy(String verifiedBy) { this.verifiedBy = verifiedBy; }
    public LocalDate getVerificationDate() { return verificationDate; }
    public void setVerificationDate(LocalDate verificationDate) { this.verificationDate = verificationDate; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}

//api
{
    "itemName": "Notebook",
    "systemQuantity": 100,
    "physicalQuantity": 95,
    "verifiedBy": "Rahul Sharma",
    "verificationDate": "2026-12-10",
    "remarks": "5 notebooks are missing from the stock"
}
