package com.codingarena.platform.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
//import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
public class Submission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The code submitted by the user
    @Lob
    private String code;

    private String language; // E.g., "Java", "Python"

    private LocalDateTime submissionTime = LocalDateTime.now();

    // The score out of 100 or number of test cases passed
    private Double score;

    // E.g., "Accepted", "Wrong Answer", "Runtime Error", "Pending"
    private String status;

    // User who made the submission
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonIgnore
    private User user;

    // Problem the submission is for
    @ManyToOne
    @JoinColumn(name = "problem_id", nullable = false)
    @JsonIgnore
    private Problem problem;
}