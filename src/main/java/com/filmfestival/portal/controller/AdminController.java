
package com.filmfestival.portal.controller;

import com.filmfestival.portal.dto.CreateUserRequest;
import com.filmfestival.portal.model.User;
import com.filmfestival.portal.service.AdminService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
@PreAuthorize("hasRole('ORGANIZER')")
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @PostMapping("/reviewers")
    public ResponseEntity<Map<String, Object>> createReviewer(
            @Valid @RequestBody CreateUserRequest request) {

        User reviewer = service.createReviewer(request);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(Map.of(
                "id", reviewer.getId(),
                "fullName", reviewer.getFullName(),
                "email", reviewer.getEmail(),
                "role", reviewer.getRole().name()
            ));
    }
}
