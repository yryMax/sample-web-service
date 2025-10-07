package com.jmendoza.springboot.twofa.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jmendoza.springboot.twofa.model.User;
import com.jmendoza.springboot.twofa.model.VerificationToken;
import com.jmendoza.springboot.twofa.repository.UserRepository;
import com.jmendoza.springboot.twofa.repository.VerificationTokenRepository;

@Service
public class VerificationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VerificationTokenRepository verificationTokenRepository;

    public boolean activateAccountIfValid(String token) {
        if (verificationTokenRepository.existsByToken(token) == false) {
            return false;
        }

        VerificationToken verificationToken = verificationTokenRepository.findByToken(token);

        String username = verificationToken.getUsername();
        Optional<User> f_user = userRepository.findById(username);

        if (f_user.isPresent() == false) {
            return false;
        }
        
        User user = f_user.get();
        user.setActivated(true);
        userRepository.save(user);

        return true;
    }

}
