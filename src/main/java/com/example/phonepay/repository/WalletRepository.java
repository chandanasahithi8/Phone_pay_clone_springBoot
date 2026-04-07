package com.example.phonepay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.phonepay.model.WalletEntity;

public interface WalletRepository extends JpaRepository<WalletEntity, Long> {

    WalletEntity findByUpiId(String upiId);
}