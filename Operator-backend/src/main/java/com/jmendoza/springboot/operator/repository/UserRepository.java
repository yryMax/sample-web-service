package com.jmendoza.springboot.operator.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jmendoza.springboot.operator.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
}
