package com.example.dto;

public class TaskDto {
	private int id;
    private String title;
    private String description;
    private String status;
    private String deadline; 

    public TaskDto(int id, String title, String description, String status, String deadline) {
    	this.id=id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.deadline = deadline;
    }
    
    public int getId() {return id;}
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getDeadline() { return deadline; }
}