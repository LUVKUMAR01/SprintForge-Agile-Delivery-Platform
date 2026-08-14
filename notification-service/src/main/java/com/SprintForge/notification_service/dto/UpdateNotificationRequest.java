package com.SprintForge.notification_service.dto;

import jakarta.validation.constraints.Size;

public class UpdateNotificationRequest {

    @Size(
        min = 3,
        max = 150,
        message = "Notification title must be between 3 and 150 characters"
    )
    private String title;

    @Size(
        max = 1000,
        message = "Notification message cannot exceed 1000 characters"
    )
    private String message;

    private String type;

    public UpdateNotificationRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}