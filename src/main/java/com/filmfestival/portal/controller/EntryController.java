
package com.filmfestival.portal.controller;

import com.filmfestival.portal.dto.*;
import com.filmfestival.portal.model.*;
import com.filmfestival.portal.service.*;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/entries")
public class EntryController {

    private final EntryService service;

    public EntryController(EntryService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasRole('FILMMAKER')")
    public ResponseEntity<FilmEntry> create(
            @Valid @RequestBody CreateEntryRequest request,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(request, user));
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('FILMMAKER')")
    public ResponseEntity<List<FilmEntry>> getMyEntries(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(service.getMyEntries(user));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('FILMMAKER')")
    public ResponseEntity<FilmEntry> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdateEntryRequest request,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(service.update(id, request, user));
    }

    @PostMapping("/{id}/submit")
    @PreAuthorize("hasRole('FILMMAKER')")
    public ResponseEntity<FilmEntry> submit(
            @PathVariable Long id,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(service.submit(id, user));
    }

    @GetMapping("/festival/{festivalId}")
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<List<FilmEntry>> getFestivalEntries(
            @PathVariable Long festivalId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) EntryStatus status,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(
            service.getFestivalEntries(
                festivalId, category, status, user
            )
        );
    }
}
