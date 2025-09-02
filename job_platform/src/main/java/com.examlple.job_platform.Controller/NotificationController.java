package com.example.job_platform.Controller;

import com.example.job_platform.Entity.Notification;
import com.example.job_platform.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    private final NotificationService notificationService;

    @Autowired
    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    public Notification sendNotification(@RequestParam String message, @RequestParam String recipient) {
        return notificationService.sendNotification(message, recipient);
    }

    @GetMapping("/recipient/{recipient}")
    public List<Notification> getNotificationsForRecipient(@PathVariable String recipient) {
        return notificationService.getNotificationsForRecipient(recipient);
    }

    @GetMapping("/{id}")
    public Optional<Notification> getNotification(@PathVariable Long id) {
        return notificationService.getNotification(id);
    }

    @PutMapping("/{id}/read")
    public Notification markAsRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }
}
