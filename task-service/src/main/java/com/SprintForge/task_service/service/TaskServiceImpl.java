package com.SprintForge.task_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.SprintForge.task_service.dto.CreateTaskRequest;
import com.SprintForge.task_service.dto.TaskResponse;
import com.SprintForge.task_service.entity.Task;
import com.SprintForge.task_service.exception.TaskNotFoundException;
import com.SprintForge.task_service.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // =========================================
    // CREATE TASK
    // =========================================

    @Override
    public TaskResponse createTask(
            Long userId,
            String username,
            CreateTaskRequest request) {

        Task task = new Task();

        task.setProjectId(request.getProjectId());

        task.setAssignedTo(request.getAssignedTo());

        // Gateway se aaya hua logged-in user
        task.setCreatedBy(userId);

        task.setTitle(request.getTitle());

        task.setDescription(request.getDescription());

        task.setStatus(
                request.getStatus() != null
                        ? request.getStatus()
                        : "TODO"
        );

        task.setPriority(
                request.getPriority() != null
                        ? request.getPriority()
                        : "MEDIUM"
        );

        LocalDateTime now = LocalDateTime.now();

        task.setCreatedAt(now);
        task.setUpdatedAt(now);

        Task saved = taskRepository.save(task);

        return mapToResponse(saved);
    }

    // =========================================
    // GET ALL TASKS
    // =========================================

    @Override
    public List<TaskResponse> getAllTasks() {

        return taskRepository
                .findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================================
    // GET TASKS BY PROJECT
    // =========================================

    @Override
    public List<TaskResponse> getTasksByProject(
            Long projectId) {

        return taskRepository
                .findByProjectId(projectId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================================
    // GET TASKS BY USER
    // =========================================

    @Override
    public List<TaskResponse> getTasksByUser(
            Long userId) {

        return taskRepository
                .findByAssignedTo(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================================
    // GET SINGLE TASK
    // =========================================

    @Override
    public TaskResponse getTaskById(
            Long taskId) {

        Task task = taskRepository
                .findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found with id: " + taskId
                        )
                );

        return mapToResponse(task);
    }

    // =========================================
    // UPDATE TASK
    // =========================================

    @Override
    public TaskResponse updateTask(
            Long taskId,
            CreateTaskRequest request,
            Long userId) {

        Task task = taskRepository
                .findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found with id: " + taskId
                        )
                );

        // OWNER AUTHORIZATION
        if (!task.getCreatedBy().equals(userId)) {

            throw new SecurityException(
                    "You are not authorized to update this task"
            );
        }

        task.setProjectId(
                request.getProjectId()
        );

        task.setAssignedTo(
                request.getAssignedTo()
        );

        task.setTitle(
                request.getTitle()
        );

        task.setDescription(
                request.getDescription()
        );

        if (request.getStatus() != null) {

            task.setStatus(
                    request.getStatus()
            );
        }

        if (request.getPriority() != null) {

            task.setPriority(
                    request.getPriority()
            );
        }

        task.setUpdatedAt(
                LocalDateTime.now()
        );

        Task updated =
                taskRepository.save(task);

        return mapToResponse(updated);
    }

    // =========================================
    // DELETE TASK
    // =========================================

    @Override
    public void deleteTask(
            Long taskId,
            Long userId) {

        Task task = taskRepository
                .findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException(
                                "Task not found with id: " + taskId
                        )
                );

        // OWNER AUTHORIZATION
        if (!task.getCreatedBy().equals(userId)) {

            throw new SecurityException(
                    "You are not authorized to delete this task"
            );
        }

        taskRepository.delete(task);
    }

    // =========================================
    // ENTITY -> DTO
    // =========================================

    private TaskResponse mapToResponse(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getProjectId(),
                task.getAssignedTo(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }
}