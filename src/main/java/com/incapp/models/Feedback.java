package com.incapp.models;

import java.sql.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int appointmentId;
    private String doctorEmail;
    private String userEmail;
    private String userName;
    private String doctorName;
    private int rating; // 1-5 stars
    private String comment;
    private Date feedbackDate;
    private String status; // "submitted", "approved", "rejected"
} 