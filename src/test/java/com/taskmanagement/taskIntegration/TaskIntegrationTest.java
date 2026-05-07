package com.taskmanagement.taskIntegration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import com.taskmanagement.dto.TaskRequest;
import com.taskmanagement.model.Status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TaskIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String baseUrl() {
        return "http://localhost:" + port + "/tasks";
    }

    @Test
    void shouldCreateAndGetTask() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Integration Task");
        request.setDueDate(LocalDate.now().plusDays(1));
        request.setStatus(Status.PENDING);

        ResponseEntity<String> createResponse =
                restTemplate.postForEntity(baseUrl(), request, String.class);

        assertEquals(200, createResponse.getStatusCode());

        // extract id manually or via ObjectMapper
    }

    @Test
    void shouldReturn404ForInvalidId() {
        ResponseEntity<String> response =
                restTemplate.getForEntity(baseUrl() + "/999", String.class);

        assertEquals(404, response.getStatusCode());
    }

    @Test
    void shouldDeleteTask() {
        TaskRequest request = new TaskRequest();
        request.setTitle("Delete Task");
        request.setDueDate(LocalDate.now().plusDays(1));

        ResponseEntity<TaskRequest> create =
                restTemplate.postForEntity(baseUrl(), request, TaskRequest.class);

        // assume id extracted

        ResponseEntity<Void> deleteResponse =
                restTemplate.exchange(baseUrl() + "/{id}",
                        HttpMethod.DELETE,
                        null,
                        Void.class,
                        "some-id");

        assertEquals(204, deleteResponse.getStatusCode());
    }
}