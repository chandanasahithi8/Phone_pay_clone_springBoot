package com.example.phonepay.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.phonepay.model.TransEntity;
import com.example.phonepay.repository.TransRepository;

import java.util.List;

@Service
public class TransService {

    @Autowired
    TransRepository transactionRepository;

    public TransEntity saveTransaction(TransEntity transaction) {

        return transactionRepository.save(transaction);
    }

    public List<TransEntity> getTransactions(String upiId) {

        return transactionRepository.findBySenderUpiOrReceiverUpi(upiId, upiId);
    }
}