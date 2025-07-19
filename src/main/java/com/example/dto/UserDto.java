package com.example.dto;

public class UserDto {
	private int id;
	private String username;
	private char role;
	
	public UserDto(int id,String username, char role) {
		this.id=id;
        this.username = username;
        this.role = role;
	}
	
	public int getId() {return id;}
    public String getUsername() { return username; }
    public char getRole() { return role; }
}
