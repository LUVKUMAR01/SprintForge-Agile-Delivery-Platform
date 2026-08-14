package com.SprintForge.notification_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SprintForge.notification_service.dto.CreateNotificationRequest;
import com.SprintForge.notification_service.dto.NotificationResponse;
import com.SprintForge.notification_service.dto.UpdateNotificationRequest;
import com.SprintForge.notification_service.service.NotificationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {

        this.notificationService =
                notificationService;
    }

    // =========================================
    // CREATE
    // =========================================

    @PostMapping
    public ResponseEntity<NotificationResponse>
            createNotification(

            @RequestHeader("X-User-Id")
            Long userId,

            @RequestHeader("X-Username")
            String username,

            @Valid
            @RequestBody
            CreateNotificationRequest request) {

        return ResponseEntity.ok(
                notificationService.createNotification(
                        userId,
                        username,
                        request
                )
        );
    }

    // =========================================
    // GET MY NOTIFICATIONS
    // =========================================

    @GetMapping
    public ResponseEntity<List<NotificationResponse>>
            getMyNotifications(

            @RequestHeader("X-User-Id")
            Long userId) {

        return ResponseEntity.ok(
                notificationService.getMyNotifications(
                        userId
                )
        );
    }

    // =========================================
    // GET UNREAD
    // =========================================

    @GetMapping("/unread")
    public ResponseEntity<List<NotificationResponse>>
            getUnreadNotifications(

            @RequestHeader("X-User-Id")
            Long userId) {

        return ResponseEntity.ok(
                notificationService.getUnreadNotifications(
                        userId
                )
        );
    }

    // =========================================
    // GET BY ID
    // =========================================

    @GetMapping("/{id}")
    public ResponseEntity<NotificationResponse>
            getNotificationById(

            @RequestHeader("X-User-Id")
            Long userId,

            @PathVariable("id")
            Long notificationId) {

        return ResponseEntity.ok(
                notificationService.getNotificationById(
                        userId,
                        notificationId
                )
        );
    }

    // =========================================
    // UPDATE
    // =========================================

    @PutMapping("/{id}")
    public ResponseEntity<NotificationResponse>
            updateNotification(

            @RequestHeader("X-User-Id")
            Long userId,

            @PathVariable("id")
            Long notificationId,

            @Valid
            @RequestBody
            UpdateNotificationRequest request) {

        return ResponseEntity.ok(
                notificationService.updateNotification(
                        userId,
                        notificationId,
                        request
                )
        );
    }

    // =========================================
    // MARK AS READ
    // =========================================

    @PatchMapping("/{id}/read")
    public ResponseEntity<NotificationResponse>
            markAsRead(

            @RequestHeader("X-User-Id")
            Long userId,

            @PathVariable("id")
            Long notificationId) {

        return ResponseEntity.ok(
                notificationService.markAsRead(
                        userId,
                        notificationId
                )
        );
    }

    // =========================================
    // DELETE
    // =========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
            deleteNotification(

            @RequestHeader("X-User-Id")
            Long userId,

            @PathVariable("id")
            Long notificationId) {

        notificationService.deleteNotification(
                userId,
                notificationId
        );

        return ResponseEntity
                .noContent()
                .build();
    }
}