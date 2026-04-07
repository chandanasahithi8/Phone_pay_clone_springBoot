package com.example.phonepay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.phonepay.model.TransEntity;
import java.util.List;

public interface TransRepository extends JpaRepository<TransEntity, Long> {

    List<TransEntity> findBySenderUpiOrReceiverUpi(String senderUpi, String receiverUpi);

}