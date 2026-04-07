package com.example.phonepay.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class TransEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String senderUpi;
    private String receiverUpi;
    private double amount;

    private LocalDateTime date;

    public Long getId() {
        return id;
    }

    public String getSenderUpi() {
        return senderUpi;
    }

    public String getReceiverUpi() {
        return receiverUpi;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setSenderUpi(String senderUpi) {
        this.senderUpi = senderUpi;
    }

    public void setReceiverUpi(String receiverUpi) {
        this.receiverUpi = receiverUpi;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}