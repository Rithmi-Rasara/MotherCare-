package com.nibm.mothercare.repository;

import com.nibm.mothercare.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository
        extends JpaRepository<Notification, Integer> {

    // Admin - Get all notifications
    List<Notification> findAllByOrderByCreatedAtDesc();

    // Mother - Get notifications by Mother ID
    List<Notification> findByMotherIdOrderByCreatedAtDesc(
            Integer motherId
    );

    // Get notifications by Mother ID using notification ID order
    List<Notification> findByMotherIdOrderByNotificationIdDesc(
            Integer motherId
    );
}