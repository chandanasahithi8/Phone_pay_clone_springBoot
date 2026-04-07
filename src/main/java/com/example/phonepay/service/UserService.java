package com.example.phonepay.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.phonepay.model.UserEntity;
import com.example.phonepay.repository.UserRepository;

import com.example.phonepay.model.WalletEntity;
import com.example.phonepay.repository.WalletRepository;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    WalletRepository walletRepository;

    public UserEntity register(UserEntity user) {

        UserEntity savedUser = userRepository.save(user);

        WalletEntity wallet = new WalletEntity();
        wallet.setUpiId(user.getUpiId());
        wallet.setBalance(0);

        walletRepository.save(wallet);

        return savedUser;
    }

    public UserEntity login(String upiId, String pin) {
        return userRepository.findByUpiIdAndPin(upiId, pin);
    }

    public UserEntity forgot(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber);
    }
}