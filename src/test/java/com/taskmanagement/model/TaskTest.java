package com.taskmanagement.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    @Test
    void shouldCreateTaskWithDefaults() {
        Task task = new Task("Title", null, null, LocalDate.now());

        assertNotNull(task.getId());
        assertEquals(Status.PENDING, task.getStatus());
    }
}