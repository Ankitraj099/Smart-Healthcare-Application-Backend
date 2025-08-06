package com.incapp.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.incapp.models.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer> {
    
    // Find feedback by doctor email
    List<Feedback> findByDoctorEmail(String doctorEmail);
    
    // Find feedback by user email
    List<Feedback> findByUserEmail(String userEmail);
    
    // Find feedback by appointment ID
    Feedback findByAppointmentId(int appointmentId);
    
    // Find feedback by status
    List<Feedback> findByStatus(String status);
    
    // Find feedback by doctor email and status
    List<Feedback> findByDoctorEmailAndStatus(String doctorEmail, String status);
    
    // Get average rating for a doctor
    @Query("SELECT AVG(f.rating) FROM Feedback f WHERE f.doctorEmail = :doctorEmail AND f.status = 'approved'")
    Double getAverageRatingByDoctorEmail(@Param("doctorEmail") String doctorEmail);
    
    // Get count of feedback for a doctor
    @Query("SELECT COUNT(f) FROM Feedback f WHERE f.doctorEmail = :doctorEmail AND f.status = 'approved'")
    Long getFeedbackCountByDoctorEmail(@Param("doctorEmail") String doctorEmail);
    
    // Get all approved feedback
    List<Feedback> findByStatusOrderByFeedbackDateDesc(String status);
} 