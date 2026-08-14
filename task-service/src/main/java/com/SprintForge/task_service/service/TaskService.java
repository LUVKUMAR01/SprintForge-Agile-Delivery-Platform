package com.SprintForge.task_service.service;

import java.util.List;

import com.SprintForge.task_service.dto.CreateTaskRequest;
import com.SprintForge.task_service.dto.TaskResponse;

public interface TaskService {

    TaskResponse createTask(
            Long userId,
            String username,
            CreateTaskRequest request
    );

    List<TaskResponse> getAllTasks();

    List<TaskResponse> getTasksByProject(
            Long projectId
    );

    List<TaskResponse> getTasksByUser(
            Long userId
    );

    TaskResponse getTaskById(
            Long taskId
    );

    TaskResponse updateTask(
            Long taskId,
            CreateTaskRequest request,
            Long userId
    );

    void deleteTask(
            Long taskId,
            Long userId
    );
}