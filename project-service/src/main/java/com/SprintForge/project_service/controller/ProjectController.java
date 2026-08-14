package com.SprintForge.project_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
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

import com.SprintForge.project_service.dto.CreateProjectRequest;
import com.SprintForge.project_service.dto.ProjectResponse;
import com.SprintForge.project_service.dto.UpdateProjectRequest;
import com.SprintForge.project_service.service.ProjectService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(
            ProjectService projectService) {

        this.projectService = projectService;
    }


    // ==========================================
    // CREATE PROJECT
    // ==========================================

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(

            @RequestHeader("X-User-Id")
            Long userId,

            @Valid
            @RequestBody
            CreateProjectRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        projectService.createProject(
                                userId,
                                request
                        )
                );
    }


    // ==========================================
    // GET PROJECT BY ID
    // ==========================================

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(

            @PathVariable
            Long id,

            @RequestHeader("X-User-Id")
            Long userId) {

        return ResponseEntity.ok(
                projectService.getProjectById(
                        id,
                        userId
                )
        );
    }


    // ==========================================
    // GET ALL MY PROJECTS
    // ==========================================

    @GetMapping
    public ResponseEntity<List<ProjectResponse>>
            getAllProjects(

            @RequestHeader("X-User-Id")
            Long userId) {

        return ResponseEntity.ok(
                projectService.getProjectsByOwnerId(
                        userId
                )
        );
    }


    // ==========================================
    // GET PROJECTS BY OWNER
    // ==========================================

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ProjectResponse>>
            getProjectsByOwnerId(

            @PathVariable
            Long ownerId,

            @RequestHeader("X-User-Id")
            Long userId) {

        if (!ownerId.equals(userId)) {

            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .build();
        }

        return ResponseEntity.ok(
                projectService.getProjectsByOwnerId(
                        ownerId
                )
        );
    }


    // ==========================================
    // UPDATE PROJECT
    // ==========================================

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse>
            updateProject(

            @PathVariable
            Long id,

            @RequestHeader("X-User-Id")
            Long userId,

            @Valid
            @RequestBody
            UpdateProjectRequest request) {

        return ResponseEntity.ok(
                projectService.updateProject(
                        id,
                        userId,
                        request
                )
        );
    }


    // ==========================================
    // DELETE PROJECT
    // ==========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(

            @PathVariable
            Long id,

            @RequestHeader("X-User-Id")
            Long userId) {

        projectService.deleteProject(
                id,
                userId
        );

        return ResponseEntity
                .noContent()
                .build();
    }
}