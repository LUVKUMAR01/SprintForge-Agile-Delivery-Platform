package com.SprintForge.audit_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.SprintForge.audit_service.dto.AuditLogResponse;
import com.SprintForge.audit_service.dto.CreateAuditRequest;
import com.SprintForge.audit_service.entity.AuditLog;
import com.SprintForge.audit_service.repository.AuditLogRepository;

@Service
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditServiceImpl(
            AuditLogRepository auditLogRepository) {

        this.auditLogRepository = auditLogRepository;
    }

    // ==========================================
    // CREATE AUDIT
    // ==========================================

    @Override
    public AuditLogResponse createAudit(
            Long userId,
            String username,
            CreateAuditRequest request) {

        AuditLog audit = new AuditLog();

        audit.setUserId(userId);
        audit.setUsername(username);

        audit.setAction(
                request.getAction()
        );

        audit.setEntityType(
                request.getEntityType()
        );

        audit.setEntityId(
                request.getEntityId()
        );

        audit.setDescription(
                request.getDescription()
        );

        audit.setCreatedAt(
                LocalDateTime.now()
        );

        AuditLog saved =
                auditLogRepository.save(audit);

        return mapToResponse(saved);
    }

    // ==========================================
    // GET MY AUDITS
    // ==========================================

    @Override
    public List<AuditLogResponse> getMyAudits(
            Long userId) {

        return auditLogRepository
                .findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ==========================================
    // GET BY ENTITY
    // ==========================================

    @Override
    public List<AuditLogResponse> getAuditsByEntity(
            String entityType,
            Long entityId) {

        return auditLogRepository
                .findByEntityTypeAndEntityIdOrderByCreatedAtDesc(
                        entityType,
                        entityId
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ==========================================
    // GET BY ID
    // ==========================================

    @Override
    public AuditLogResponse getAuditById(
            Long userId,
            Long auditId) {

        AuditLog audit =
                auditLogRepository
                        .findById(auditId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Audit not found"
                                )
                        );

        if (!audit.getUserId().equals(userId)) {

            throw new RuntimeException(
                    "You are not authorized to access this audit"
            );
        }

        return mapToResponse(audit);
    }

    // ==========================================
    // DELETE
    // ==========================================

    @Override
    public void deleteAudit(
            Long userId,
            Long auditId) {

        AuditLog audit =
                auditLogRepository
                        .findById(auditId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Audit not found"
                                )
                        );

        if (!audit.getUserId().equals(userId)) {

            throw new RuntimeException(
                    "You are not authorized to delete this audit"
            );
        }

        auditLogRepository.delete(audit);
    }

    // ==========================================
    // ENTITY -> DTO
    // ==========================================

    private AuditLogResponse mapToResponse(
            AuditLog audit) {

        return new AuditLogResponse(
                audit.getId(),
                audit.getUserId(),
                audit.getUsername(),
                audit.getAction(),
                audit.getEntityType(),
                audit.getEntityId(),
                audit.getDescription(),
                audit.getCreatedAt()
        );
    }
}