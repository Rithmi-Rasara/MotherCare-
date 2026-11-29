package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.Reminder;
import com.nibm.mothercare.service.MedicationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mothers")
public class MedicationController {

    private final MedicationService medicationService;

    public MedicationController(MedicationService medicationService) {
        this.medicationService = medicationService;
    }

    // Get prescriptions and reminders
    @GetMapping("/{motherId}/medications")
    public ResponseEntity<?> getMedications(
            @PathVariable int motherId
    ) {
        try {

            List<Map<String, Object>> medications =
                    medicationService.getMedications(motherId);

            return ResponseEntity.ok(medications);

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", e.getMessage())
            );
        }
    }

    // Update reminder status
    @PutMapping("/{motherId}/medications/reminders/{reminderId}/status")
    public ResponseEntity<?> updateReminderStatus(
            @PathVariable int motherId,
            @PathVariable int reminderId,
            @RequestParam String status
    ) {
        try {

            Reminder reminder =
                    medicationService.updateReminderStatus(
                            motherId,
                            reminderId,
                            status
                    );

            return ResponseEntity.ok(reminder);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", e.getMessage())
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", e.getMessage())
            );
        }
    }
}