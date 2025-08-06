package com.incapp.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.incapp.models.Feedback;
import com.incapp.services.FeedbackService;

@RestController
@RequestMapping("/feedback")
@CrossOrigin(origins = "*")
public class FeedbackController {
    
    @Autowired
    private FeedbackService feedbackService;
    
    // Submit new feedback
    @PostMapping("/submit")
    public ResponseEntity<Feedback> submitFeedback(@RequestBody Feedback feedback) {
        Feedback savedFeedback = feedbackService.submitFeedback(feedback);
        return ResponseEntity.ok(savedFeedback);
    }
    
    // Get all feedback
    @GetMapping("/all")
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        List<Feedback> feedbackList = feedbackService.getAllFeedback();
        return ResponseEntity.ok(feedbackList);
    }
    
    // Get feedback by ID
    @GetMapping("/{id}")
    public ResponseEntity<Feedback> getFeedbackById(@PathVariable int id) {
        Optional<Feedback> feedback = feedbackService.getFeedbackById(id);
        return feedback.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    // Get feedback by doctor email
    @GetMapping("/doctor/{doctorEmail}")
    public ResponseEntity<List<Feedback>> getFeedbackByDoctor(@PathVariable String doctorEmail) {
        List<Feedback> feedbackList = feedbackService.getFeedbackByDoctorEmail(doctorEmail);
        return ResponseEntity.ok(feedbackList);
    }
    
    // Get feedback by user email
    @GetMapping("/user/{userEmail}")
    public ResponseEntity<List<Feedback>> getFeedbackByUser(@PathVariable String userEmail) {
        List<Feedback> feedbackList = feedbackService.getFeedbackByUserEmail(userEmail);
        return ResponseEntity.ok(feedbackList);
    }
    
    // Get feedback by appointment ID
    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<Feedback> getFeedbackByAppointment(@PathVariable int appointmentId) {
        Feedback feedback = feedbackService.getFeedbackByAppointmentId(appointmentId);
        return feedback != null ? ResponseEntity.ok(feedback) : ResponseEntity.notFound().build();
    }
    
    // Get approved feedback for a doctor
    @GetMapping("/doctor/{doctorEmail}/approved")
    public ResponseEntity<List<Feedback>> getApprovedFeedbackByDoctor(@PathVariable String doctorEmail) {
        List<Feedback> feedbackList = feedbackService.getApprovedFeedbackByDoctor(doctorEmail);
        return ResponseEntity.ok(feedbackList);
    }
    
    // Get average rating for a doctor
    @GetMapping("/doctor/{doctorEmail}/rating")
    public ResponseEntity<Double> getAverageRatingByDoctor(@PathVariable String doctorEmail) {
        Double averageRating = feedbackService.getAverageRatingByDoctor(doctorEmail);
        return ResponseEntity.ok(averageRating != null ? averageRating : 0.0);
    }
    
    // Get feedback count for a doctor
    @GetMapping("/doctor/{doctorEmail}/count")
    public ResponseEntity<Long> getFeedbackCountByDoctor(@PathVariable String doctorEmail) {
        Long count = feedbackService.getFeedbackCountByDoctor(doctorEmail);
        return ResponseEntity.ok(count != null ? count : 0L);
    }
    
    // Update feedback status
    @PutMapping("/{id}/status")
    public ResponseEntity<Feedback> updateFeedbackStatus(@PathVariable int id, @RequestParam String status) {
        Feedback updatedFeedback = feedbackService.updateFeedbackStatus(id, status);
        return updatedFeedback != null ? ResponseEntity.ok(updatedFeedback) : ResponseEntity.notFound().build();
    }
    
    // Delete feedback
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFeedback(@PathVariable int id) {
        boolean deleted = feedbackService.deleteFeedback(id);
        return deleted ? ResponseEntity.ok("Feedback deleted successfully") : ResponseEntity.notFound().build();
    }
    
    // Get all approved feedback
    @GetMapping("/approved")
    public ResponseEntity<List<Feedback>> getAllApprovedFeedback() {
        List<Feedback> feedbackList = feedbackService.getAllApprovedFeedback();
        return ResponseEntity.ok(feedbackList);
    }
} 