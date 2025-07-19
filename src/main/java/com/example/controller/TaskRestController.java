package com.example.controller;

import com.example.dto.TaskDto;
import com.example.entities.Tasks;
import com.example.entities.Users;
import com.example.repository.TaskRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class TaskRestController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/api/tasks")
    public List<TaskDto> getTasksAsJson(HttpSession session ) {
    	Users user =  (Users) session.getAttribute("user");
        List<Tasks> tasks = taskRepository.findByUser(user);
        return tasks.stream()
                .map(task -> new TaskDto(
                		task.getId(),
                        task.getTitle(),
                        task.getDesc(),
                        convertStatus(task.getStatus()),
                        task.getFormattedDate()))
                .collect(Collectors.toList());
    }
    
    @PostMapping("/tasks/update-status")
    public ResponseEntity<String> updateTaskStatus(@RequestBody Map<String, String> payload) {
        String taskId = payload.get("id");
        String newStatus = payload.get("status");

        if (taskId == null || newStatus == null) {
            return ResponseEntity.badRequest().body("Нет данных");
        }

        int id = Integer.valueOf(taskId);

        return taskRepository.findById(id)
                .map(task -> {
                    task.setStatus(newStatus);
                    taskRepository.save(task);
                    return ResponseEntity.ok("Статус обновлён");
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    
    private String convertStatus(String dbStatus) {
        if (dbStatus == null) return "status-new";

        switch (dbStatus.toLowerCase()) {
            case "new":
            case "status-new":
                return "status-new";
            case "in progress":
            case "status-in-progress":
                return "status-in-progress";
            case "completed":
            case "status-completed":
                return "status-completed";
            default:
                return "status-new";
        }
    }
}
