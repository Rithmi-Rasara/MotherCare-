package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.Notification;
import com.nibm.mothercare.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService
    ) {
        this.notificationService = notificationService;
    }

    // Save notification
    @PostMapping("/save")
    public Notification saveNotification(
            @RequestParam Integer motherId,
            @RequestParam String title,
            @RequestParam String message,
            @RequestParam String type
    ) {

        return notificationService.saveNotification(
                motherId,
                title,
                message,
                type
        );
    }

    // Get notifications by mother ID
    @GetMapping("/{motherId}")
    public List<Notification> getNotifications(
            @PathVariable Integer motherId
    ) {

        return notificationService.getNotifications(motherId);
    }

    // Mark as read
    @PutMapping("/read/{notificationId}")
    public Notification markAsRead(
            @PathVariable Integer notificationId
    ) {

        return notificationService.markAsRead(notificationId);
    }
}