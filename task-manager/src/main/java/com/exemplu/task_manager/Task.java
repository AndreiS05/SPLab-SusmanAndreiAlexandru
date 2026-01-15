package com.exemplu.task_manager;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String description;
    
    private boolean completed;
    
    @Column(name = "day_name") 
    private String day; 

    public Task() {}

    public Task(String description, boolean completed, String day) {
        this.description = description;
        this.completed = completed;
        this.day = day;
    }

    // Getters si Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public String getDay() { return day; }
    public void setDay(String day) { this.day = day; }
}