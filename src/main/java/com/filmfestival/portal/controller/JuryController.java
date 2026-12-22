
package com.filmfestival.portal.controller;

import com.filmfestival.portal.dto.*;
import com.filmfestival.portal.model.*;
import com.filmfestival.portal.service.JuryService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/jury")
public class JuryController {

    private final JuryService service;

    public JuryController(JuryService service) {
        this.service = service;
    }

    @PostMapping("/assignments")
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<ReviewAssignment> assign(
            @Valid @RequestBody AssignReviewerRequest request,
            @AuthenticationPrincipal User organizer) {

        ReviewAssignment assignment = service.assign(
            request.entryId(),
            request.reviewerId(),
            organizer
        );

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(assignment);
    }

    @GetMapping("/assignments/my")
    @PreAuthorize("hasRole('REVIEWER')")
    public ResponseEntity<List<ReviewAssignment>> getMyAssignments(
            @AuthenticationPrincipal User reviewer) {

        return ResponseEntity.ok(service.getMyAssignments(reviewer));
    }

    @PostMapping("/assignments/{id}/review")
    @PreAuthorize("hasRole('REVIEWER')")
    public ResponseEntity<ReviewAssignment> submitReview(
            @PathVariable Long id,
            @Valid @RequestBody ReviewRequest request,
            @AuthenticationPrincipal User reviewer) {

        return ResponseEntity.ok(
            service.submitReview(id, request, reviewer)
        );
    }

    @GetMapping("/entries/{entryId}/reviews")
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<List<ReviewAssignment>> getReviews(
            @PathVariable Long entryId,
            @AuthenticationPrincipal User organizer) {

        return ResponseEntity.ok(
            service.getEntryReviews(entryId, organizer)
        );
    }
}
