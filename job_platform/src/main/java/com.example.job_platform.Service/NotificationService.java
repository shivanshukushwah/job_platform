package com.example.job_platform.Service;

import com.example.job_platform.Entity.Notification;
import com.example.job_platform.Repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;

    @Autowired
    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public Notification sendNotification(String message, String recipient) {
        Notification notification = new Notification(message, recipient);
        return notificationRepository.save(notification);
    }

    public List<Notification> getNotificationsForRecipient(String recipient) {
        // You can add a custom query in the repository for this
        return notificationRepository.findAll(); // Replace with custom query if needed
    }

    public Optional<Notification> getNotification(Long id) {
        return notificationRepository.findById(id);
    }

    public Notification markAsRead(Long id) {
        Optional<Notification> optional = notificationRepository.findById(id);
        if (optional.isPresent()) {
            Notification notification = optional.get();
            notification.setRead(true);
            return notificationRepository.save(notification);
        }
        return null;
    }
}
