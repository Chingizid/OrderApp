package com.example.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;
import com.example.entities.Users;
import com.example.repository.TaskRepository;
import com.example.entities.Tasks;


@Controller
public class UserOrderList {
	
	@Autowired
	private TaskRepository taskRepository;
	
	@GetMapping("/user")
	public String showPage(HttpSession session, Model model) {
		Users user =  (Users) session.getAttribute("user");
		model.addAttribute("username", user.getUsername());
		List<Tasks> tasks = taskRepository.findByUser(user);
		model.addAttribute("tasks", tasks != null ? tasks : new ArrayList<>());
		return "user";
	}
}
