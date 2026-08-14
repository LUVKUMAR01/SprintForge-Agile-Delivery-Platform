package com.SprintForge.task_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SprintForge.task_service.entity.Task;

public interface TaskRepository
        extends JpaRepository<Task, Long> {

    List<Task> findByProjectId(Long projectId);

    List<Task> findByAssignedTo(Long assignedTo);

    List<Task> findByCreatedBy(Long createdBy);
}