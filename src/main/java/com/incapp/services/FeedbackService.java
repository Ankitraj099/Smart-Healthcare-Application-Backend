package com.incapp.services;

import java.sql.Date;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.incapp.models.Feedback;
import com.incapp.repositories.FeedbackRepository;

@Service
public class FeedbackService {
    
    @Autowired
    private FeedbackRepository feedbackRepository;
    
    // Submit new feedback
    public Feedback submitFeedback(Feedback feedback) {
        feedback.setFeedbackDate(new Date(System.currentTimeMillis()));
        // For testing purposes, automatically approve feedback
        feedback.setStatus("approved");
        return feedbackRepository.save(feedback);
    }
    
    // Get all feedback
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }
    
    // Get feedback by ID
    public Optional<Feedback> getFeedbackById(int id) {
        return feedbackRepository.findById(id);
    }
    
    // Get feedback by doctor email
    public List<Feedback> getFeedbackByDoctorEmail(String doctorEmail) {
        return feedbackRepository.findByDoctorEmail(doctorEmail);
    }
    
    // Get feedback by user email
    public List<Feedback> getFeedbackByUserEmail(String userEmail) {
        return feedbackRepository.findByUserEmail(userEmail);
    }
    
    // Get feedback by appointment ID
    public Feedback getFeedbackByAppointmentId(int appointmentId) {
        return feedbackRepository.findByAppointmentId(appointmentId);
    }
    
    // Get approved feedback for a doctor
    public List<Feedback> getApprovedFeedbackByDoctor(String doctorEmail) {
        return feedbackRepository.findByDoctorEmailAndStatus(doctorEmail, "approved");
    }
    
    // Get average rating for a doctor
    public Double getAverageRatingByDoctor(String doctorEmail) {
        return feedbackRepository.getAverageRatingByDoctorEmail(doctorEmail);
    }
    
    // Get feedback count for a doctor
    public Long getFeedbackCountByDoctor(String doctorEmail) {
        return feedbackRepository.getFeedbackCountByDoctorEmail(doctorEmail);
    }
    
    // Update feedback status
    public Feedback updateFeedbackStatus(int id, String status) {
        Optional<Feedback> optionalFeedback = feedbackRepository.findById(id);
        if (optionalFeedback.isPresent()) {
            Feedback feedback = optionalFeedback.get();
            feedback.setStatus(status);
            return feedbackRepository.save(feedback);
        }
        return null;
    }
    
    // Delete feedback
    public boolean deleteFeedback(int id) {
        if (feedbackRepository.existsById(id)) {
            feedbackRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // Get all approved feedback
    public List<Feedback> getAllApprovedFeedback() {
        return feedbackRepository.findByStatusOrderByFeedbackDateDesc("approved");
    }
} 