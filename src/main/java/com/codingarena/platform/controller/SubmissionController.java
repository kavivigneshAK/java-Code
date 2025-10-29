package com.codingarena.platform.controller;

import com.codingarena.platform.model.Submission;
import com.codingarena.platform.service.SubmissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {

    @Autowired
    private SubmissionService submissionService;

    // POST: /api/submissions/{problemId}
    @PostMapping("/{problemId}")
    public ResponseEntity<Submission> submitCode(
            @PathVariable Long problemId,
            @RequestBody Submission submission,
            // Automatically get the authenticated user's details
            @AuthenticationPrincipal UserDetails userDetails) {

        // NOTE: You'll need to fetch the User ID from the UserDetails object for production.
        Long userId = 1L; // Placeholder for demonstration

        // Create the submission and start asynchronous execution
        Submission newSubmission = submissionService.createSubmission(problemId, submission, userId);

        // Returns the submission object with status "Pending" immediately
        return ResponseEntity.accepted().body(newSubmission);
    }

    // GET: /api/submissions/{id} - To check status/results later
    @GetMapping("/{id}")
    public ResponseEntity<Submission> getSubmissionDetails(@PathVariable Long id) {
        // TODO: Implement logic to retrieve the submission result from the repository
        return ResponseEntity.notFound().build();
    }
}