package com.example.phonepay.model;

import jakarta.persistence.*;

@Entity
public class WalletEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String upiId;
    private double balance;

    public Long getId() {
        return id;
    }

    public String getUpiId() {
        return upiId;
    }

    public double getBalance() {
        return balance;
    }

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}