package com.SprintForge.task_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SprintForge.task_service.dto.CreateTaskRequest;
import com.SprintForge.task_service.dto.TaskResponse;
import com.SprintForge.task_service.service.TaskService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // =========================================
    // CREATE TASK
    // =========================================

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(

            @RequestHeader("X-User-Id")
            Long userId,

            @RequestHeader("X-Username")
            String username,

            @Valid
            @RequestBody
            CreateTaskRequest request) {

        return ResponseEntity.ok(
                taskService.createTask(
                        userId,
                        username,
                        request
                )
        );
    }

    // =========================================
    // GET ALL TASKS
    // =========================================

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {

        return ResponseEntity.ok(
                taskService.getAllTasks()
        );
    }

    // =========================================
    // GET TASKS BY PROJECT
    // =========================================

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TaskResponse>>
    getTasksByProject(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(
                taskService.getTasksByProject(
                        projectId
                )
        );
    }

    // =========================================
    // GET TASKS BY USER
    // =========================================

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskResponse>>
    getTasksByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                taskService.getTasksByUser(
                        userId
                )
        );
    }

    // =========================================
    // GET SINGLE TASK
    // =========================================

    @GetMapping("/{taskId}")
    public ResponseEntity<TaskResponse> getTask(
            @PathVariable Long taskId) {

        return ResponseEntity.ok(
                taskService.getTaskById(
                        taskId
                )
        );
    }

    // =========================================
    // UPDATE TASK
    // =========================================

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponse> updateTask(

            @PathVariable Long taskId,

            @RequestHeader("X-User-Id")
            Long userId,

            @Valid
            @RequestBody
            CreateTaskRequest request) {

        return ResponseEntity.ok(
                taskService.updateTask(
                        taskId,
                        request,
                        userId
                )
        );
    }

    // =========================================
    // DELETE TASK
    // =========================================

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(

            @PathVariable Long taskId,

            @RequestHeader("X-User-Id")
            Long userId) {

        taskService.deleteTask(
                taskId,
                userId
        );

        return ResponseEntity
                .noContent()
                .build();
    }
}