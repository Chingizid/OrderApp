package com.example.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tasks")
public class Tasks {
	
	@Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false,
               foreignKey = @ForeignKey(name = "fk_tasks_user"))
    private Users user;
	
	@Column(name = "title")
	private String title;
	
	@Column(name = "description", length = 1000)
	private String desc;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "date")
	private LocalDateTime date;
	
	public int getId() {
		return id;
	}
	
	public Users getUsername() {
		return user;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getDesc() {
		return desc;
	}
	
	public String getStatus() {
		return status;
	}
	public LocalDateTime getDate() {
		return date;
	}
	
	public String getFormattedDate() {
	    if (this.date == null) {
	        return "Не указано";
	    }
	    return this.date.toLocalDate().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
	}
	
	public void setUsername(Users user) {
		this.user= user;	
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void setDesc(String desc) {
		this.desc = desc;
	}
	
	public void setStatus(String status) {
		this.status = status;
	}
	
	public void setFormattedDate(String dateString) {
	       if (dateString == null || dateString.isEmpty()) {
	           this.date = null;
	           return;
	       }
	       this.date = LocalDate.parse(dateString).atStartOfDay();
	}
	
	
}
