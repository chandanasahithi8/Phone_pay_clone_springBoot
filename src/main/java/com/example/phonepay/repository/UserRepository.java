package com.example.phonepay.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.phonepay.model.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findByUpiIdAndPin(String upiId, String pin);

    UserEntity findByPhoneNumber(String phoneNumber);
}