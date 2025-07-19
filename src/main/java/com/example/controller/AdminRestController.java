package com.example.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.dto.TaskDto;
import com.example.dto.UserDto;
import com.example.entities.Tasks;
import com.example.entities.Users;
import com.example.repository.TaskRepository;
import com.example.repository.UserRepository;

@RestController
public class AdminRestController {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
    private TaskRepository taskRepo;
	
	@GetMapping("/api/users")
	public List<UserDto> getUsers(){
		return userRepo.findAll().stream()
				.filter(user -> user.getRole() == 'u')
                .map(user -> new UserDto(
                		user.getId(),
                        user.getUsername(),
                        user.getRole()))
                .collect(Collectors.toList());
    }
	
	@PostMapping("/admin")
	public void createNewTask(@RequestParam ("title") String title,
							  @RequestParam ("description") String desc,
							  @RequestParam ("date") String date,
							  @RequestParam("userId") Integer userId ){
		Users user = userRepo.findById(userId)
	            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "User not found"));
		Tasks task = new Tasks();
		task.setTitle(title);
		task.setDesc(desc);
		task.setFormattedDate(date);
		task.setUsername(user);
		task.setStatus("Новая");
		taskRepo.save(task);
	}
	@DeleteMapping("/api/delete")
    public ResponseEntity<?> deleteTask(@RequestParam Integer taskId) {
        if (!taskRepo.existsById(taskId)) {
            return ResponseEntity.notFound().build();
        }

        taskRepo.deleteById(taskId);
        return ResponseEntity.ok().build();
    }
	
	@GetMapping("/user/{userId}")
    public List<TaskDto> getTasksByUser(@PathVariable Integer userId) {
        Users user = new Users();
        user.setId(userId);
        List<Tasks> tasks = taskRepo.findByUser(user);
        
        return tasks.stream()
            .map(task -> new TaskDto(
                task.getId(),
                task.getTitle(),
                task.getDesc(),
                task.getStatus(),
                task.getFormattedDate()
            ))
            .collect(Collectors.toList());
    }
}
