package com.example.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entities.Tasks;
import com.example.entities.Users;

public interface TaskRepository extends JpaRepository<Tasks, Integer> {
	List<Tasks> findByUser(Users user);
}
