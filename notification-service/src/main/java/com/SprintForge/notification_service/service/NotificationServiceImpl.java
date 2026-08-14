package com.SprintForge.notification_service.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.SprintForge.notification_service.client.AuditClient;
import com.SprintForge.notification_service.dto.CreateAuditRequest;
import com.SprintForge.notification_service.dto.CreateNotificationRequest;
import com.SprintForge.notification_service.dto.NotificationResponse;
import com.SprintForge.notification_service.dto.UpdateNotificationRequest;
import com.SprintForge.notification_service.entity.Notification;
import com.SprintForge.notification_service.exception.ResourceNotFoundException;
import com.SprintForge.notification_service.repository.NotificationRepository;

@Service
public class NotificationServiceImpl
        implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final AuditClient auditClient;

    public NotificationServiceImpl(
            NotificationRepository notificationRepository,
            AuditClient auditClient) {

        this.notificationRepository = notificationRepository;
        this.auditClient = auditClient;
    }

    // =========================================
    // CREATE
    // =========================================

    @Override
    public NotificationResponse createNotification(
            Long userId,
            String username,
            CreateNotificationRequest request) {

        Notification notification =
                new Notification();

        notification.setUserId(userId);

        notification.setTitle(
                request.getTitle()
        );

        notification.setMessage(
                request.getMessage()
        );

        notification.setType(
                request.getType()
        );

        notification.setRead(false);

        LocalDateTime now =
                LocalDateTime.now();

        notification.setCreatedAt(now);
        notification.setUpdatedAt(now);

        Notification saved =
                notificationRepository.save(notification);

        // =========================================
        // AUDIT SERVICE
        // =========================================

        try {

            auditClient.createAudit(

                    userId,

                    username,

                    new CreateAuditRequest(
                            "CREATED",
                            "NOTIFICATION",
                            saved.getId(),
                            "User created notification"
                    )
            );

        } catch (Exception e) {

            System.out.println(
                    "Audit Service unavailable: "
                    + e.getMessage()
            );
        }

        return mapToResponse(saved);
    }

    // =========================================
    // GET MY NOTIFICATIONS
    // =========================================

    @Override
    public List<NotificationResponse> getMyNotifications(
            Long userId) {

        return notificationRepository
                .findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================================
    // GET UNREAD
    // =========================================

    @Override
    public List<NotificationResponse> getUnreadNotifications(
            Long userId) {

        return notificationRepository
                .findByUserIdAndReadFalseOrderByCreatedAtDesc(
                        userId
                )
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // =========================================
    // GET BY ID
    // =========================================

    @Override
    public NotificationResponse getNotificationById(
            Long userId,
            Long notificationId) {

        Notification notification =
                notificationRepository
                        .findById(notificationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Notification not found with id: "
                                                + notificationId
                                )
                        );

        if (!notification.getUserId().equals(userId)) {

            throw new SecurityException(
                    "You are not authorized to access this notification"
            );
        }

        return mapToResponse(notification);
    }

    // =========================================
    // UPDATE
    // =========================================

    @Override
    public NotificationResponse updateNotification(
            Long userId,
            Long notificationId,
            UpdateNotificationRequest request) {

        Notification notification =
                notificationRepository
                        .findById(notificationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Notification not found with id: "
                                                + notificationId
                                )
                        );

        if (!notification.getUserId().equals(userId)) {

            throw new SecurityException(
                    "You are not authorized to update this notification"
            );
        }

        if (request.getTitle() != null
                && !request.getTitle().isBlank()) {

            notification.setTitle(
                    request.getTitle()
            );
        }

        if (request.getMessage() != null) {

            notification.setMessage(
                    request.getMessage()
            );
        }

        if (request.getType() != null
                && !request.getType().isBlank()) {

            notification.setType(
                    request.getType()
            );
        }

        notification.setUpdatedAt(
                LocalDateTime.now()
        );

        Notification updated =
                notificationRepository.save(notification);

        return mapToResponse(updated);
    }

    // =========================================
    // DELETE
    // =========================================

    @Override
    public void deleteNotification(
            Long userId,
            Long notificationId) {

        Notification notification =
                notificationRepository
                        .findById(notificationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Notification not found with id: "
                                                + notificationId
                                )
                        );

        if (!notification.getUserId().equals(userId)) {

            throw new SecurityException(
                    "You are not authorized to delete this notification"
            );
        }

        notificationRepository.delete(notification);
    }

    // =========================================
    // MARK AS READ
    // =========================================

    @Override
    public NotificationResponse markAsRead(
            Long userId,
            Long notificationId) {

        Notification notification =
                notificationRepository
                        .findById(notificationId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Notification not found with id: "
                                                + notificationId
                                )
                        );

        if (!notification.getUserId().equals(userId)) {

            throw new SecurityException(
                    "You are not authorized to modify this notification"
            );
        }

        notification.setRead(true);

        notification.setUpdatedAt(
                LocalDateTime.now()
        );

        Notification updated =
                notificationRepository.save(notification);

        return mapToResponse(updated);
    }

    // =========================================
    // ENTITY -> DTO
    // =========================================

    private NotificationResponse mapToResponse(
            Notification notification) {

        return new NotificationResponse(

                notification.getId(),

                notification.getUserId(),

                notification.getTitle(),

                notification.getMessage(),

                notification.getType(),

                notification.isRead(),

                notification.getCreatedAt(),

                notification.getUpdatedAt()
        );
    }
}