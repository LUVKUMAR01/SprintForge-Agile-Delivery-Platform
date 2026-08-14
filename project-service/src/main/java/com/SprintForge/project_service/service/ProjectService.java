package com.SprintForge.project_service.service;

import java.util.List;

import com.SprintForge.project_service.dto.CreateProjectRequest;
import com.SprintForge.project_service.dto.ProjectResponse;
import com.SprintForge.project_service.dto.UpdateProjectRequest;

public interface ProjectService {

    ProjectResponse createProject(
            Long ownerId,
            CreateProjectRequest request
    );

    ProjectResponse getProjectById(
            Long id,
            Long ownerId
    );

    List<ProjectResponse> getProjectsByOwnerId(
            Long ownerId
    );

    ProjectResponse updateProject(
            Long id,
            Long ownerId,
            UpdateProjectRequest request
    );

    void deleteProject(
            Long id,
            Long ownerId
    );
}