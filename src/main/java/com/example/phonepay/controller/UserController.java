package com.example.phonepay.controller;
import com.example.phonepay.service.UserService;
import com.example.phonepay.model.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/register")
    public UserEntity register(@RequestBody UserEntity user) {

        return userService.register(user);
    }

    @PostMapping("/login")
    public UserEntity login(@RequestBody UserEntity user) {

        return userService.login(user.getUpiId(), user.getPin());
    }

    @GetMapping("/forgot/{phoneNumber}")
    public UserEntity forgot(@PathVariable String phoneNumber) {
        return userService.forgot(phoneNumber);
    }
}