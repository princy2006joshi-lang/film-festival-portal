
package com.filmfestival.portal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/health")
    public Map<String, String> health() {

        return Map.of(
            "service", "Film Festival Submission Portal",
            "status", "UP",
            "timestamp", LocalDateTime.now().toString()
        );
    }

    @GetMapping("/api/v1/status")
    public Map<String, String> status() {

        return Map.of(
            "application", "Film Festival Submission Portal",
            "version", "1.0.0",
            "status", "Running"
        );
    }
}
