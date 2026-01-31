package com.ferme.msauth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ferme.msauth.entity.User;

public interface UserRepository 
extends JpaRepository<User, Long> {

Optional<User> findByUsername(String username);
}

