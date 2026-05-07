package com.taskmanagement.dto;

import java.time.LocalDate;

import com.taskmanagement.model.Status;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

public class TaskRequest {

	@NotNull(message = "Title is required")
    private String title;
    private String description;
    private Status status;
    @NotNull(message = "Due date is required")
    @Future(message = "Due date must be in the future")
    private LocalDate dueDate;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	public LocalDate getDueDate() {
		return dueDate;
	}
	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

    
}