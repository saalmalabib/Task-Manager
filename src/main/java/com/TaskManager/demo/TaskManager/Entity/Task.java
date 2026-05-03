package com.TaskManager.demo.TaskManager.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String priority;
    private LocalDate deadline;
    private boolean completed;

    public Task(Long id, String title, String description, String priority, boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    public Long getId(){
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {return priority;}

    public LocalDate getDeadline() {return deadline;}

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    };

    public void setDescription(String description) {
        this.description = description;
    };

    public void setPriority(String priority) {this.priority = priority;}

    public void setDeadline(LocalDate deadline) {this.deadline = deadline;}

    public void setCompleted(boolean completed) {this.completed = completed;};

    public Task() {}
}
