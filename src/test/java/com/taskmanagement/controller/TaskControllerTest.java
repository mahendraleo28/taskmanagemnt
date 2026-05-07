package com.taskmanagement.controller;

import com.taskmanagement.model.Task;
import com.taskmanagement.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TaskControllerTest {

    private TaskService service = Mockito.mock(TaskService.class);
    private TaskController controller = new TaskController(service);

    @Test
    void shouldGetTaskById() {
        Task task = new Task("Test", null, null, LocalDate.now());

        Mockito.when(service.getById("1")).thenReturn(task);

        ResponseEntity<Task> response = controller.get("1");

        assertEquals(200, response.getStatusCode());
        assertEquals("Test", response.getBody().getTitle());
    }
}