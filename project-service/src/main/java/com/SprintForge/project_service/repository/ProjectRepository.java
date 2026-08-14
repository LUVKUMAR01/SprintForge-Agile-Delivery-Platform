package com.SprintForge.project_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SprintForge.project_service.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByOwnerId(Long ownerId);
}