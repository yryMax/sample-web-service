package com.jmendoza.springboot.twofa.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.jmendoza.springboot.twofa.model.User;

import java.util.UUID;

@Service
public class MailService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    public void sendVerificationEmail(String toEmail, String token) {
        String verificationUrl = "http://localhost:8081/verify?token=" + token;
        
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Email Verification");
        message.setText("Click the following link to verify your email: " + verificationUrl);
        
        mailSender.send(message);
    }

}
