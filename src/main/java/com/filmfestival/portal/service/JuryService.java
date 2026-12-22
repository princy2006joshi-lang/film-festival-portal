
package com.filmfestival.portal.service;

import com.filmfestival.portal.dto.ReviewRequest;
import com.filmfestival.portal.model.*;
import com.filmfestival.portal.repository.*;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class JuryService {

    private final ReviewAssignmentRepository assignmentRepository;
    private final FilmEntryRepository entryRepository;
    private final UserRepository userRepository;
    private final FestivalService festivalService;

    public JuryService(
            ReviewAssignmentRepository assignmentRepository,
            FilmEntryRepository entryRepository,
            UserRepository userRepository,
            FestivalService festivalService) {

        this.assignmentRepository = assignmentRepository;
        this.entryRepository = entryRepository;
        this.userRepository = userRepository;
        this.festivalService = festivalService;
    }

    @Transactional
    public ReviewAssignment assign(
            Long entryId,
            Long reviewerId,
            User organizer) {

        FilmEntry entry = entryRepository.findById(entryId)
            .orElseThrow(() ->
                new IllegalArgumentException("Entry not found")
            );

        festivalService.verifyOwnership(entry.getFestival(), organizer);

        if (entry.getStatus() == EntryStatus.DRAFT) {
            throw new IllegalArgumentException(
                "Only submitted films can be assigned"
            );
        }

        if (entry.isDecisionPublished()) {
            throw new IllegalArgumentException(
                "Published entries cannot receive new assignments"
            );
        }

        User reviewer = userRepository.findById(reviewerId)
            .orElseThrow(() ->
                new IllegalArgumentException("Reviewer not found")
            );

        if (reviewer.getRole() != Role.REVIEWER) {
            throw new IllegalArgumentException(
                "Selected user is not a reviewer"
            );
        }

        if (assignmentRepository.existsByEntryAndReviewer(entry, reviewer)) {
            throw new IllegalArgumentException(
                "This reviewer is already assigned to this entry"
            );
        }

        ReviewAssignment assignment = new ReviewAssignment();

        assignment.setEntry(entry);
        assignment.setReviewer(reviewer);

        return assignmentRepository.save(assignment);
    }

    public List<ReviewAssignment> getMyAssignments(User reviewer) {
        return assignmentRepository.findByReviewer(reviewer);
    }

    @Transactional
    public ReviewAssignment submitReview(
            Long assignmentId,
            ReviewRequest request,
            User reviewer) {

        ReviewAssignment assignment =
            assignmentRepository.findById(assignmentId)
                .orElseThrow(() ->
                    new IllegalArgumentException("Assignment not found")
                );

        if (!assignment.getReviewer().getId().equals(reviewer.getId())) {
            throw new AccessDeniedException(
                "This assignment does not belong to you"
            );
        }

        if (assignment.getEntry().isDecisionPublished()) {
            throw new IllegalArgumentException(
                "Reviews are frozen after decision publication"
            );
        }

        assignment.setScore(request.score());
        assignment.setNotes(request.notes());
        assignment.setReviewedAt(LocalDateTime.now());

        return assignmentRepository.save(assignment);
    }

    public List<ReviewAssignment> getEntryReviews(
            Long entryId,
            User organizer) {

        FilmEntry entry = entryRepository.findById(entryId)
            .orElseThrow(() ->
                new IllegalArgumentException("Entry not found")
            );

        festivalService.verifyOwnership(entry.getFestival(), organizer);

        return assignmentRepository.findByEntry(entry);
    }
}
