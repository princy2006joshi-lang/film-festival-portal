
package com.filmfestival.portal.service;

import com.filmfestival.portal.dto.DecisionRequest;
import com.filmfestival.portal.model.*;
import com.filmfestival.portal.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class DecisionService {

    private final FilmEntryRepository entryRepository;
    private final NotificationRepository notificationRepository;
    private final FestivalService festivalService;

    public DecisionService(
            FilmEntryRepository entryRepository,
            NotificationRepository notificationRepository,
            FestivalService festivalService) {

        this.entryRepository = entryRepository;
        this.notificationRepository = notificationRepository;
        this.festivalService = festivalService;
    }

    @Transactional
    public Map<String, Object> publish(
            Long entryId,
            DecisionRequest request,
            User organizer) {

        FilmEntry entry = entryRepository.findByIdForUpdate(entryId)
            .orElseThrow(() ->
                new IllegalArgumentException("Entry not found")
            );

        festivalService.verifyOwnership(entry.getFestival(), organizer);

        if (entry.getStatus() == EntryStatus.DRAFT) {
            throw new IllegalArgumentException(
                "Draft entries cannot receive decisions"
            );
        }

        // Repeated publication must not create another notification.
        if (entry.isDecisionPublished()) {

            return Map.of(
                "message", "Decision was already published",
                "entryId", entry.getId(),
                "decision", entry.getFinalDecision().name(),
                "published", true
            );
        }

        entry.setFinalDecision(request.decision());
        entry.setDecisionPublished(true);
        entry.setDecisionPublishedAt(LocalDateTime.now());

        Notification notification = new Notification();

        notification.setRecipient(entry.getFilmmaker());
        notification.setEntry(entry);
        notification.setType("DECISION_PUBLISHED");
        notification.setMessage(
            "The decision for your film '" +
            entry.getTitle() + "' is " +
            request.decision().name()
        );

        // Both database changes are part of this transaction.
        entryRepository.save(entry);
        notificationRepository.save(notification);

        return Map.of(
            "message", "Decision published successfully",
            "entryId", entry.getId(),
            "decision", request.decision().name(),
            "published", true
        );
    }

    public Map<String, Object> getDecision(
            Long entryId,
            User currentUser) {

        FilmEntry entry = entryRepository.findById(entryId)
            .orElseThrow(() ->
                new IllegalArgumentException("Entry not found")
            );

        boolean isFilmmaker =
            entry.getFilmmaker().getId().equals(currentUser.getId());

        boolean isOrganizer =
            entry.getFestival().getOrganizer().getId()
                .equals(currentUser.getId());

        if (!isFilmmaker && !isOrganizer) {
            throw new org.springframework.security.access.AccessDeniedException(
                "You cannot view this decision"
            );
        }

        if (!entry.isDecisionPublished() && !isOrganizer) {
            throw new org.springframework.security.access.AccessDeniedException(
                "Decision has not been published"
            );
        }

        return Map.of(
            "entryId", entry.getId(),
            "decision", entry.getFinalDecision() == null
                ? "PENDING" : entry.getFinalDecision().name(),
            "published", entry.isDecisionPublished()
        );
    }

    @Transactional
    public FilmEntry shortlist(Long entryId, User organizer) {

        FilmEntry entry = entryRepository.findByIdForUpdate(entryId)
            .orElseThrow(() ->
                new IllegalArgumentException("Entry not found")
            );

        festivalService.verifyOwnership(entry.getFestival(), organizer);

        if (entry.getStatus() != EntryStatus.SUBMITTED) {
            throw new IllegalArgumentException(
                "Only submitted entries can be shortlisted"
            );
        }

        if (entry.isDecisionPublished()) {
            throw new IllegalArgumentException(
                "Published entries cannot be shortlisted"
            );
        }

        entry.setStatus(EntryStatus.SHORTLISTED);

        return entryRepository.save(entry);
    }
}
