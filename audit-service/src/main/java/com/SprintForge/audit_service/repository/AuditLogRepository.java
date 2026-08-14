package com.SprintForge.audit_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SprintForge.audit_service.entity.AuditLog;

public interface AuditLogRepository
        extends JpaRepository<AuditLog, Long> {

    List<AuditLog>
    findByUserIdOrderByCreatedAtDesc(Long userId);

    List<AuditLog>
    findByEntityTypeAndEntityIdOrderByCreatedAtDesc(
            String entityType,
            Long entityId
    );
}