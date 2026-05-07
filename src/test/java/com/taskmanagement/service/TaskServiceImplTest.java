package com.taskmanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.taskmanagement.dto.TaskRequest;
import com.taskmanagement.exception.TaskNotFoundException;
import com.taskmanagement.model.Status;
import com.taskmanagement.model.Task;
import com.taskmanagement.repository.TaskRepository;

class TaskServiceImplTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskServiceImpl service;

    public TaskServiceImplTest() {
        repository = mock(TaskRepository.class);
        service = new TaskServiceImpl(repository);
    }

    @Test
    void shouldCreateTask() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Test Task");
        request.setDueDate(LocalDate.now().plusDays(1));
        request.setStatus(Status.PENDING);

        Task savedTask = new Task("Test Task", null, Status.PENDING, request.getDueDate());

        when(repository.save(any(Task.class))).thenReturn(savedTask);

        Task result = service.create(request);

        assertNotNull(result);
        assertEquals("Test Task", result.getTitle());
    }

    @Test
    void shouldThrowExceptionWhenTaskNotFound() {
        when(repository.findById("1")).thenReturn(Optional.empty());

        assertThrows(TaskNotFoundException.class, () -> service.getById("1"));
    }

    @Test
    void shouldUpdateTask() {
        Task existing = new Task("Old", null, Status.PENDING, LocalDate.now().plusDays(1));

        when(repository.findById("1")).thenReturn(Optional.of(existing));
        when(repository.save(any())).thenReturn(existing);

        TaskRequest update = new TaskRequest();
        update.setTitle("Updated");

        Task result = service.update("1", update);

        assertEquals("Updated", result.getTitle());
    }

    @Test
    void shouldDeleteTask() {
        Task task = new Task("Task", null, Status.PENDING, LocalDate.now().plusDays(1));

        when(repository.findById("1")).thenReturn(Optional.of(task));

        service.delete("1");

        verify(repository, times(1)).delete("1");
    }
}