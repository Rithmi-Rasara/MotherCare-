package com.nibm.mothercare.service;

import com.nibm.mothercare.entity.Feedback;
import com.nibm.mothercare.repository.FeedbackRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackService(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    // Save feedback
    public Feedback saveFeedback(Feedback feedback) {

        if (feedback.getMotherId() == null) {
            throw new IllegalArgumentException("Mother ID is required");
        }

        if (feedback.getMessage() == null ||
                feedback.getMessage().trim().isEmpty()) {
            throw new IllegalArgumentException("Feedback message is required");
        }

        if (feedback.getRating() == null ||
                feedback.getRating() < 1 ||
                feedback.getRating() > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        feedback.setCreatedAt(LocalDateTime.now().toString());

        return feedbackRepository.save(feedback);
    }

    // Get all feedback
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }
}