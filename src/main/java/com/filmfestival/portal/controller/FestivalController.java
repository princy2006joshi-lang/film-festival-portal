
package com.filmfestival.portal.controller;

import com.filmfestival.portal.dto.CreateFestivalRequest;
import com.filmfestival.portal.model.Festival;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.service.FestivalService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/festivals")
public class FestivalController {

    private final FestivalService service;

    public FestivalController(FestivalService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<Festival> create(
            @Valid @RequestBody CreateFestivalRequest request,
            @AuthenticationPrincipal User user) {

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.create(request, user));
    }

    @GetMapping
    public ResponseEntity<List<Festival>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Festival> getById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<List<Festival>> getMine(
            @AuthenticationPrincipal User user) {

        return ResponseEntity.ok(service.getMine(user));
    }
}
