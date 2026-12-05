package com.taskflow.api.controllers;

import com.taskflow.api.model.Task;
import com.taskflow.api.services.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET /api/v1/tasks
    // GET /api/v1/tasks?completed=false
    // GET /api/v1/tasks?search=primera
    @GetMapping
    public List<Task> getTasks(@RequestParam(required = false) Boolean completed,
                               @RequestParam(required = false) String search) {
        return taskService.filterTasks(completed, search);
    }

    // GET /api/v1/tasks/1
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/v1/tasks
    @PostMapping
    public Task createTask(@RequestParam String title,
                           @RequestParam(required = false) String description) {
        return taskService.createTask(title, description);
    }

    // PUT /api/v1/tasks/1/complete
    @PutMapping("/{id}/complete")
    public ResponseEntity<Task> completeTask(@PathVariable Long id) {
        return taskService.markAsCompleted(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}