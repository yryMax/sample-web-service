package com.jmendoza.springboot.twofa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jmendoza.springboot.twofa.model.VerificationToken;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
    VerificationToken findByToken(String token);
    boolean existsByToken(String token);
}