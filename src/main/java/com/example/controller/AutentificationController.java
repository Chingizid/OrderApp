package com.example.controller;

import java.util.Map;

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
public class AutentificationController {
	
	@GetMapping("/autentification")
	public String showAutentification() {
		return"autentification";
	}
	
	@Autowired
	private UserRepository userRepo;
	
	@PostMapping("/autentification")
	public ResponseEntity<?> handleEnter(
			@RequestParam("login") String login,
			@RequestParam("password") String password,
			HttpSession session){
		Users user = userRepo.findByUsername(login);
		
		//Проверка данных
	    if (user == null) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body("Пользователя не существует");
	    }
	    
	    // Проверка пароля
	    if (!user.getPassword().equals(password)) {
	        return ResponseEntity.status(HttpStatus.CONFLICT).body("Неправильный пароль");
	    }
	    
	    char role = user.getRole(); // Получаем как char
	    String roleStr = String.valueOf(role).trim().toLowerCase(); 
	    // Проверка роли и редирект
	    if ("a".equals(roleStr)) {
	    	session.setAttribute("admin", user);
	    	return ResponseEntity.ok(Map.of("redirect", "/admin"));
	    } else if ("u".equals(roleStr)) {
	    	session.setAttribute("user", user);
	    	return ResponseEntity.ok(Map.of("redirect", "/user"));
	    } else {
	    	return ResponseEntity.badRequest().body("Роль не определена");
	    }
	}
}