package com.SprintForge.project_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.SprintForge.project_service.dto.CreateProjectRequest;
import com.SprintForge.project_service.dto.ProjectResponse;
import com.SprintForge.project_service.dto.UpdateProjectRequest;
import com.SprintForge.project_service.entity.Project;
import com.SprintForge.project_service.repository.ProjectRepository;



@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectServiceImpl(
            ProjectRepository projectRepository) {

        this.projectRepository = projectRepository;
    }

    // ==========================================
    // CREATE PROJECT
    // ==========================================

    @Override
    public ProjectResponse createProject(
            Long ownerId,
            CreateProjectRequest request) {

        Project project = new Project();

        project.setOwnerId(ownerId);

        project.setName(
                request.getName()
        );

        project.setDescription(
                request.getDescription()
        );

        LocalDateTime now =
                LocalDateTime.now();

        project.setCreatedAt(now);
        project.setUpdatedAt(now);

        Project savedProject =
                projectRepository.save(project);

        return mapToResponse(savedProject);
    }


    // ==========================================
    // GET PROJECT BY ID
    // ==========================================
    
    @Cacheable(
    	    value = "projects",
    	    key = "#id + '-' + #ownerId"
    	)

    @Override
    public ProjectResponse getProjectById(
            Long id,
            Long ownerId) {

        Project project =
                projectRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found with id: "
                                                + id
                                )
                        );

        // OWNER AUTHORIZATION
        if (!project.getOwnerId().equals(ownerId)) {

            throw new RuntimeException(
                    "You are not authorized to access this project"
            );
        }

        return mapToResponse(project);
    }


    // ==========================================
    // GET PROJECTS BY OWNER
    // ==========================================

    @Override
    public List<ProjectResponse> getProjectsByOwnerId(
            Long ownerId) {

        return projectRepository
                .findByOwnerId(ownerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    // ==========================================
    // UPDATE PROJECT
    // ==========================================
    
    @CachePut(
    	    value = "projects",
    	    key = "#id + '-' + #ownerId"
    	)

    @Override
    public ProjectResponse updateProject(
            Long id,
            Long ownerId,
            UpdateProjectRequest request) {

        Project project =
                projectRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found with id: "
                                                + id
                                )
                        );

        // OWNER AUTHORIZATION
        if (!project.getOwnerId().equals(ownerId)) {

            throw new RuntimeException(
                    "You are not authorized to update this project"
            );
        }

        // Update only when value is provided
        if (request.getName() != null
                && !request.getName().isBlank()) {

            project.setName(
                    request.getName()
            );
        }

        if (request.getDescription() != null) {

            project.setDescription(
                    request.getDescription()
            );
        }

        project.setUpdatedAt(
                LocalDateTime.now()
        );

        Project updatedProject =
                projectRepository.save(project);

        return mapToResponse(updatedProject);
    }


    // ==========================================
    // DELETE PROJECT
    // ==========================================

    
    @CacheEvict(
    	    value = "projects",
    	    key = "#id + '-' + #ownerId"
    	)
    @Override
    public void deleteProject(
            Long id,
            Long ownerId) {

        Project project =
                projectRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Project not found with id: "
                                                + id
                                )
                        );

        // OWNER AUTHORIZATION
        if (!project.getOwnerId().equals(ownerId)) {

            throw new RuntimeException(
                    "You are not authorized to delete this project"
            );
        }

        projectRepository.delete(project);
    }


    // ==========================================
    // ENTITY -> DTO
    // ==========================================

    private ProjectResponse mapToResponse(
            Project project) {

        return new ProjectResponse(

                project.getId(),

                project.getOwnerId(),

                project.getName(),

                project.getDescription(),

                project.getCreatedAt(),

                project.getUpdatedAt()
        );
    }
}