package com.nibm.mothercare.controller;

import com.nibm.mothercare.entity.Feedback;
import com.nibm.mothercare.service.FeedbackService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {

    private final FeedbackService feedbackService;

    public FeedbackController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    // Submit feedback from mother
    @PostMapping
    public ResponseEntity<?> submitFeedback(
            @RequestBody Feedback feedback) {

        try {
            Feedback savedFeedback =
                    feedbackService.saveFeedback(feedback);

            return ResponseEntity.ok(savedFeedback);

        } catch (IllegalArgumentException e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Get all feedback
    @GetMapping
    public ResponseEntity<List<Feedback>> getAllFeedback() {

        return ResponseEntity.ok(
                feedbackService.getAllFeedback()
        );
    }
}