package com.example.bank.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String holderName;

    @Column(unique = true)
    private String accountNumber;

    private double balance;

    public Account() {}

    public Account(String holderName, String accountNumber, double balance) {
        this.holderName = holderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getHolderName() { return holderName; }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    public void setHolderName(String holderName) { this.holderName = holderName; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public void setBalance(double balance) { this.balance = balance; }
}
