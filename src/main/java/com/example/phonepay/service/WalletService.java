package com.example.phonepay.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.phonepay.model.WalletEntity;
import com.example.phonepay.repository.WalletRepository;
import com.example.phonepay.repository.TransRepository;
import com.example.phonepay.model.TransEntity;

@Service
public class WalletService {

    @Autowired
    WalletRepository walletRepository;

    @Autowired
    TransRepository transRepository;

    public WalletEntity addMoney(String upiId, double amount) {



            WalletEntity wallet = walletRepository.findByUpiId(upiId);

            if(wallet == null){
                wallet = new WalletEntity();
                wallet.setUpiId(upiId);
                wallet.setBalance(0);
            }

            wallet.setBalance(wallet.getBalance() + amount);

            return walletRepository.save(wallet);

    }

    public String sendMoney(String senderUpi, String receiverUpi, double amount) {

        WalletEntity sender = walletRepository.findByUpiId(senderUpi);
        WalletEntity receiver = walletRepository.findByUpiId(receiverUpi);

        if(sender == null){
            return "Sender wallet not found";
        }

        if(receiver == null){
            return "Receiver wallet not found";
        }

        if(sender.getBalance() < amount){
            return "Insufficient Balance";
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        walletRepository.save(sender);
        walletRepository.save(receiver);

        // save transaction
        TransEntity trans = new TransEntity();
        trans.setSenderUpi(senderUpi);
        trans.setReceiverUpi(receiverUpi);
        trans.setAmount(amount);
        trans.setDate(java.time.LocalDateTime.now());

        transRepository.save(trans);

        return "Transaction Successful";
    }

    public double getBalance(String upiId) {


        WalletEntity wallet = walletRepository.findByUpiId(upiId);

        if(wallet == null){
            return 0;
        }


        return wallet.getBalance();

    }
}