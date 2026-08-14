package com.SprintForge.audit_service.service;

import java.util.List;

import com.SprintForge.audit_service.dto.AuditLogResponse;
import com.SprintForge.audit_service.dto.CreateAuditRequest;

public interface AuditService {

    AuditLogResponse createAudit(
            Long userId,
            String username,
            CreateAuditRequest request
    );

    List<AuditLogResponse> getMyAudits(
            Long userId
    );

    List<AuditLogResponse> getAuditsByEntity(
            String entityType,
            Long entityId
    );

    AuditLogResponse getAuditById(
            Long userId,
            Long auditId
    );

    void deleteAudit(
            Long userId,
            Long auditId
    );
}