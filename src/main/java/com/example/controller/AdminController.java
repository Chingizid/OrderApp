package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.entities.Users;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
	 
	@GetMapping("/admin")
	public String showPage(HttpSession session, Model model){
		Users user =  (Users) session.getAttribute("admin");
		model.addAttribute("username", user.getUsername());
		return("admin");
	}
}
