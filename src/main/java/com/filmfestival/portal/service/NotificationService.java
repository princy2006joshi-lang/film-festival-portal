
package com.filmfestival.portal.service;

import com.filmfestival.portal.model.Notification;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.repository.NotificationRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repository;

    public NotificationService(NotificationRepository repository) {
        this.repository = repository;
    }

    public List<Notification> getMyNotifications(User user) {
        return repository.findByRecipientOrderByCreatedAtDesc(user);
    }

    @Transactional
    public Notification markAsRead(Long id, User user) {

        Notification notification = repository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException("Notification not found")
            );

        if (!notification.getRecipient().getId().equals(user.getId())) {
            throw new AccessDeniedException(
                "You cannot access this notification"
            );
        }

        notification.setRead(true);

        return repository.save(notification);
    }

    public long getUnreadCount(User user) {
        return repository.findByRecipientAndReadFalse(user).size();
    }
}
