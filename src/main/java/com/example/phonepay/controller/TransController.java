package com.example.phonepay.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.phonepay.model.TransEntity;
import com.example.phonepay.service.TransService;

import java.util.List;

@RestController
@RequestMapping("/transaction")
@CrossOrigin(origins = "http://localhost:3000")
public class TransController {

    @Autowired
    TransService transactionService;

    @GetMapping("/{upiId}")
    public List<TransEntity> getTransactions(@PathVariable String upiId) {

        return transactionService.getTransactions(upiId);
    }
}