package com.example.phonepay.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.phonepay.model.WalletEntity;
import com.example.phonepay.service.WalletService;

@RestController
@RequestMapping("/wallet")
@CrossOrigin(origins = "http://localhost:3000")
public class WalletController {

    @Autowired
    WalletService walletService;

    @PostMapping("/addMoney")
    public WalletEntity addMoney(@RequestBody WalletEntity wallet) {

        return walletService.addMoney(wallet.getUpiId(), wallet.getBalance());
    }

    @PostMapping("/sendMoney")
    public String sendMoney(@RequestBody WalletEntity wallet,
                                  @RequestParam String receiverUpi) {

        return walletService.sendMoney(wallet.getUpiId(), receiverUpi, wallet.getBalance());
    }

    @GetMapping("/balance/{upiId}")
    public double balance(@PathVariable String upiId) {

        return walletService.getBalance(upiId);
    }
}