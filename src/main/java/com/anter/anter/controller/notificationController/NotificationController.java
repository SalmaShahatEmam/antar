package com.anter.anter.controller.notificationController;

import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.dto.notification.NotificationDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.notifications.Notification;
import com.anter.anter.model.users.User;
import com.anter.anter.service.notificationService.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;
    @Autowired
    private TokenHandler tokenHandler;

    // GET /api/notifications?isRead=false
    // Gets all notifications for the authenticated user, optionally filtered by read status.
    @GetMapping("all-notification")
    public ResponseEntity<List<NotificationDto>> getNotifications(
            @RequestHeader("Authorization") String key,
            @RequestParam(required = false) Boolean isRead) {
        String tokenParse = key.substring(7);
        String email=  tokenHandler.getEmail(tokenParse);
        List<NotificationDto> notifications = notificationService.getNotificationsForUser(email, isRead);
        return ResponseEntity.ok(notifications);
    }

    // POST /api/notifications/{id}/read
    // Marks a specific notification as read.
    @PostMapping("/{id}/read")
    public ResponseEntity<MessageToAll> markAsRead(
            @PathVariable Long id,
            @RequestHeader("Authorization") String key) {
        String tokenParse = key.substring(7);
        String email=  tokenHandler.getEmail(tokenParse);
        notificationService.markAsRead(id, email);
        return ResponseEntity.noContent().build();
    }

    // POST /api/notifications/read-all
    // Marks all notifications for the user as read.
    @PostMapping("/read-all")
    public ResponseEntity<MessageToAll> markAllAsRead( @RequestHeader("Authorization") String key) {
        String tokenParse = key.substring(7);
        String email=  tokenHandler.getEmail(tokenParse);
        notificationService.markAllAsRead(email);
        return ResponseEntity.noContent().build();
    }

    // POST /api/notifications/{id}/unread
    // Marks a specific notification as unread.
    @PostMapping("/{id}/unread")
    public ResponseEntity<MessageToAll> markAsUnread(
            @PathVariable Long id,
            @RequestHeader("Authorization") String key) {
        String tokenParse = key.substring(7);
        String email=  tokenHandler.getEmail(tokenParse);
        notificationService.markAsUnread(id, email);
        return ResponseEntity.noContent().build();
    }
}