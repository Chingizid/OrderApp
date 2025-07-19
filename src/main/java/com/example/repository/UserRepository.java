package com.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.entities.Users;

public interface UserRepository extends JpaRepository<Users, Integer> {
	Users findByUsername(String username);
}
