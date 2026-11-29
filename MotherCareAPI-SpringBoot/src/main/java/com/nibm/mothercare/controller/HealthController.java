package com.nibm.mothercare.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.Map;

/** Simple endpoint for checking that the API process is reachable over the network. */
@RestController
public class HealthController {

    @GetMapping("/api/health")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP",
                "application", "MotherCare API",
                "timestamp", OffsetDateTime.now().toString()
        );
    }
}
