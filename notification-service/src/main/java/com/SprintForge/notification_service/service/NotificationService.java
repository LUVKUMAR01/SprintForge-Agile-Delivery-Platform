package com.SprintForge.notification_service.service;

import java.util.List;

import com.SprintForge.notification_service.dto.CreateNotificationRequest;
import com.SprintForge.notification_service.dto.NotificationResponse;
import com.SprintForge.notification_service.dto.UpdateNotificationRequest;

public interface NotificationService {

    NotificationResponse createNotification(
            Long userId,
            String username,
            CreateNotificationRequest request
    );

    List<NotificationResponse> getMyNotifications(
            Long userId
    );

    List<NotificationResponse> getUnreadNotifications(
            Long userId
    );

    NotificationResponse getNotificationById(
            Long userId,
            Long notificationId
    );

    NotificationResponse updateNotification(
            Long userId,
            Long notificationId,
            UpdateNotificationRequest request
    );

    void deleteNotification(
            Long userId,
            Long notificationId
    );

    NotificationResponse markAsRead(
            Long userId,
            Long notificationId
    );
}