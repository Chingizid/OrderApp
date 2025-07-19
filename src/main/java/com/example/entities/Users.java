package com.example.entities;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class Users {
	
	@Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
	
	@Column(name = "username")
	private String username;
	
	@Column(name="password")
	private String password;
	
	@Column(name = "role")
	private char role;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonIgnore
	private List<Tasks> tasks;
	
	public int getId() {
		return id;
	}
	
	public String getUsername() {
		return username;
	}
	
	public String getPassword() {
		return password;
	}
	
	public char getRole() {
		return role;
	}
	
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public void setUsername(String username) {
		this.username= username;	
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public void setRole(char role) {
		this.role = role;
	}
}
