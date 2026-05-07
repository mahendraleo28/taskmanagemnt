package com.taskmanagement.service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanagement.dto.TaskRequest;
import com.taskmanagement.exception.TaskNotFoundException;
import com.taskmanagement.model.Status;
import com.taskmanagement.model.Task;
import com.taskmanagement.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repository;

    public TaskServiceImpl(TaskRepository repository) {
        this.repository = repository;
    }

    @Override
    public Task create(TaskRequest request) {

        if (request.getTitle() == null) {
            throw new IllegalArgumentException("Title is required");
        }

        validateDueDate(request.getDueDate());

        Task task = new Task(
                request.getTitle(),
                request.getDescription(),
                request.getStatus(),
                request.getDueDate()
        );

        return repository.save(task);
    }

    @Override
    public Task getById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));
    }

    @Override
    public Task update(String id, TaskRequest request) {

        Task task = getById(id);

        if (request.getTitle() != null) task.setTitle(request.getTitle());
        if (request.getDescription() != null) task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());

        if (request.getDueDate() != null) {
            validateDueDate(request.getDueDate());
            task.setDueDate(request.getDueDate());
        }

        return repository.save(task);
    }

    @Override
    public void delete(String id) {
        if (!repository.findById(id).isPresent()) {
            throw new TaskNotFoundException("Task not found");
        }
        repository.delete(id);
    }

    @Override
    public List<Task> getAll(Status status, int page, int size) {

        List<Task> tasks = repository.findAll();

        // ✅ Filtering
        if (status != null) {
            tasks = tasks.stream()
                    .filter(task -> task.getStatus() == status)
                    .toList();
        }

        // ✅ Sorting by due date
        tasks = tasks.stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .toList();

        // ✅ Pagination
        int start = page * size;
        int end = Math.min(start + size, tasks.size());

        if (start >= tasks.size()) {
            return List.of(); // empty list if page out of bounds
        }

        return tasks.subList(start, end);
    }
    
    private void validateDueDate(LocalDate dueDate) {
        if (dueDate == null) {
            throw new IllegalArgumentException("Due date is required");
        }

        if (!dueDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Due date must be in the future");
        }
    }
}