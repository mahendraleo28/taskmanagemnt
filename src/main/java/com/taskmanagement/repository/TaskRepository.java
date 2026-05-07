package com.taskmanagement.repository;

import java.util.List;
import java.util.Optional;

import com.taskmanagement.model.Task;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(String id);
    List<Task> findAll();
    void delete(String id);
}