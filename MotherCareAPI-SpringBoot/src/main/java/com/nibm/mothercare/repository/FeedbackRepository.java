package com.nibm.mothercare.repository;

import com.nibm.mothercare.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {

    // Get all feedback ordered by newest first
    List<Feedback> findAllByOrderByCreatedAtDesc();

    // Get feedback belonging to a specific mother
    List<Feedback> findByMotherIdOrderByCreatedAtDesc(Integer motherId);
}