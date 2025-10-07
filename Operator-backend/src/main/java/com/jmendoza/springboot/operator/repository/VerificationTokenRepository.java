package com.jmendoza.springboot.operator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jmendoza.springboot.operator.model.VerificationToken;

public interface VerificationTokenRepository extends JpaRepository<VerificationToken, Long> {
    VerificationToken findByToken(String token);
    boolean existsByToken(String token);
}