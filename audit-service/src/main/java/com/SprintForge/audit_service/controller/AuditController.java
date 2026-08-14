package com.SprintForge.audit_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SprintForge.audit_service.dto.AuditLogResponse;
import com.SprintForge.audit_service.dto.CreateAuditRequest;
import com.SprintForge.audit_service.service.AuditService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/audits")
public class AuditController {

    private final AuditService auditService;

    public AuditController(AuditService auditService) {
        this.auditService = auditService;
    }

    // ==========================================
    // CREATE AUDIT
    // ==========================================

    @PostMapping
    public ResponseEntity<AuditLogResponse> createAudit(

            @RequestHeader("X-User-Id")
            Long userId,

            @RequestHeader("X-Username")
            String username,

            @Valid
            @RequestBody
            CreateAuditRequest request) {

        return ResponseEntity.ok(
                auditService.createAudit(
                        userId,
                        username,
                        request
                )
        );
    }

    // ==========================================
    // GET MY AUDITS
    // ==========================================

    @GetMapping
    public ResponseEntity<List<AuditLogResponse>> getMyAudits(

            @RequestHeader("X-User-Id")
            Long userId) {

        return ResponseEntity.ok(
                auditService.getMyAudits(userId)
        );
    }

    // ==========================================
    // GET AUDITS BY ENTITY
    // ==========================================

    @GetMapping("/entity")
    public ResponseEntity<List<AuditLogResponse>>
    getAuditsByEntity(

            @RequestParam String entityType,

            @RequestParam Long entityId) {

        return ResponseEntity.ok(
                auditService.getAuditsByEntity(
                        entityType,
                        entityId
                )
        );
    }

    // ==========================================
    // GET AUDIT BY ID
    // ==========================================

    @GetMapping("/{id}")
    public ResponseEntity<AuditLogResponse> getAuditById(

            @RequestHeader("X-User-Id")
            Long userId,

            @PathVariable Long id) {

        return ResponseEntity.ok(
                auditService.getAuditById(
                        userId,
                        id
                )
        );
    }

    // ==========================================
    // DELETE AUDIT
    // ==========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAudit(

            @RequestHeader("X-User-Id")
            Long userId,

            @PathVariable Long id) {

        auditService.deleteAudit(
                userId,
                id
        );

        return ResponseEntity
                .noContent()
                .build();
    }
}