package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.entities.Users;
import com.example.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class RegisterController {

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "register";
    }
    
    @Autowired
    private UserRepository userRepo;
    
    @PostMapping("/register")
    public ResponseEntity<?> handleRegistration(
            @RequestParam("role") char role,
            @RequestParam("login") String login,
            @RequestParam("password") String password,
            HttpSession session) {
    
    	Users user = userRepo.findByUsername(login);
    	if(user == null ) {
    		createUser(role,login,password);
    		session.setAttribute("user", user);
    		return ResponseEntity.ok().build();
    	}
    	else {
    		return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("Пользователь уже существует");
    	}
    }
    
    public void createUser(char role, String login, String password) {
    	Users user = new Users();
    	user.setRole(role);
    	user.setPassword(password);
    	user.setUsername(login);
    	userRepo.save(user);
    }
}