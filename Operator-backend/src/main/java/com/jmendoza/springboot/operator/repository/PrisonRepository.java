package com.jmendoza.springboot.operator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jmendoza.springboot.operator.model.Prison;

@Repository
public interface PrisonRepository extends JpaRepository<Prison, Long> {
}
