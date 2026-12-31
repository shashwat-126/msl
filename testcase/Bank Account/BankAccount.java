package com.example.MsLab_Demo.bankaccount;

import jakarta.persistence.*;

@Entity
@Table(name = "bankaccount")
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountNumber;
    private String holderName;
    private String accountType;
    private Double balance;
    private String branch;

    public BankAccount() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) { this.holderName = holderName; }
    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
}

//api
{
    "accountNumber": "ACC1001",
    "holderName": "Rahul Sharma",
    "accountType": "Savings",
    "balance": 35000.00,
    "branch": "Bangalore"
}
