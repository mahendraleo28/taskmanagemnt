package com.taskmanagement.service;

import java.util.List;

import com.taskmanagement.dto.TaskRequest;
import com.taskmanagement.model.Status;
import com.taskmanagement.model.Task;

public interface TaskService {
    Task create(TaskRequest request);
    Task getById(String id);
    Task update(String id, TaskRequest request);
    void delete(String id);
    List<Task> getAll(Status status, int page, int size);
}