package com.SprintForge.notification_service.dto;

public class CreateAuditRequest {

    private String action;
    private String entityType;
    private Long entityId;
    private String description;

    public CreateAuditRequest() {
    }

    public CreateAuditRequest(
            String action,
            String entityType,
            Long entityId,
            String description) {

        this.action = action;
        this.entityType = entityType;
        this.entityId = entityId;
        this.description = description;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}