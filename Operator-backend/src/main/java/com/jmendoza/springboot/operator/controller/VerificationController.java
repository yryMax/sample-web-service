package com.jmendoza.springboot.operator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jmendoza.springboot.operator.service.VerificationService;

@RestController
public class VerificationController {
    
    @Autowired
    private VerificationService VerificationService;

    @GetMapping("/verify")
    public String verifyUser(@RequestParam("token") String token) {
        boolean isVerified = verifyToken(token);
        
        if (isVerified) {
            return "Email verification successful!";
        } else {
            return "Invalid or expired token.";
        }
    }
    
    private boolean verifyToken(String token) {
        return VerificationService.activateAccountIfValid(token);
    }
}
