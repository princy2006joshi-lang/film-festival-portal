
package com.filmfestival.portal.repository;

import com.filmfestival.portal.model.*;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByRecipientOrderByCreatedAtDesc(User recipient);

    List<Notification> findByRecipientAndReadFalse(User recipient);

    Optional<Notification> findByEntryAndRecipientAndType(
        FilmEntry entry,
        User recipient,
        String type
    );
}
