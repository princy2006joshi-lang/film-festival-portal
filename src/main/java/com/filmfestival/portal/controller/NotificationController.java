
package com.filmfestival.portal.controller;

import com.filmfestival.portal.model.Notification;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.service.NotificationService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Notification>> getMine(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(service.getMyNotifications(user));
    }

    @GetMapping("/unread-count")
    public ResponseEntity<Map<String, Long>> getUnreadCount(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
            Map.of("unreadCount", service.getUnreadCount(user))
        );
    }

    @PatchMapping("/{id}/read")
    public ResponseEntity<Notification> markAsRead(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(service.markAsRead(id, user));
    }
}
