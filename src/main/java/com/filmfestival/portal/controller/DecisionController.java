
package com.filmfestival.portal.controller;

import com.filmfestival.portal.dto.DecisionRequest;
import com.filmfestival.portal.model.FilmEntry;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.service.DecisionService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/decisions")
public class DecisionController {

    private final DecisionService service;

    public DecisionController(DecisionService service) {
        this.service = service;
    }

    @PostMapping("/{entryId}/shortlist")
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<FilmEntry> shortlist(
            @PathVariable Long entryId,
            @AuthenticationPrincipal User organizer) {

        return ResponseEntity.ok(
            service.shortlist(entryId, organizer)
        );
    }

    @PostMapping("/{entryId}/publish")
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<Map<String, Object>> publish(
            @PathVariable Long entryId,
            @Valid @RequestBody DecisionRequest request,
            @AuthenticationPrincipal User organizer) {

        return ResponseEntity.ok(
            service.publish(entryId, request, organizer)
        );
    }

    @GetMapping("/{entryId}")
    public ResponseEntity<Map<String, Object>> getDecision(
            @PathVariable Long entryId,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
            service.getDecision(entryId, user)
        );
    }
}
