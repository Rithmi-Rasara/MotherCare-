package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.Notification;
import com.nibm.mothercare.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(
            NotificationRepository notificationRepository
    ) {
        this.notificationRepository = notificationRepository;
    }

    // Save notification
    public Notification saveNotification(
            Integer motherId,
            String title,
            String message,
            String type
    ) {

        Notification notification = new Notification();

        notification.setMotherId(motherId);
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setType(type);
        notification.setCreatedAt(LocalDateTime.now().toString());
        notification.setIsRead(false);

        return notificationRepository.save(notification);
    }

    // Get notifications for a mother
    public List<Notification> getNotifications(Integer motherId) {

        return notificationRepository
                .findByMotherIdOrderByNotificationIdDesc(motherId);
    }

    // Mark notification as read
    public Notification markAsRead(Integer notificationId) {

        Notification notification = notificationRepository
                .findById(notificationId)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found")
                );

        notification.setIsRead(true);

        return notificationRepository.save(notification);
    }
}