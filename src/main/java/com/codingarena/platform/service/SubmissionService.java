package com.codingarena.platform.service;

import com.codingarena.platform.model.Submission;
import com.codingarena.platform.model.Problem;
import com.codingarena.platform.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubmissionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    @Autowired
    private ProblemService problemService; // To fetch TestCases

    @Autowired
    private CodeExecutionService codeExecutionService; // The core execution logic

    // Handles initial submission request
    public Submission createSubmission(Long problemId, Submission submission, Long userId) {
        // 1. Fetch related entities
        Problem problem = problemService.getProblemById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found."));
        // TODO: Fetch User entity using userId

        // 2. Set initial state
        submission.setProblem(problem);
        // submission.setUser(user); // Set the retrieved User entity
        submission.setStatus("Pending");
        submission.setScore(0.0);

        Submission savedSubmission = submissionRepository.save(submission);

        // 3. Asynchronously trigger the execution process
        codeExecutionService.executeCode(savedSubmission.getId(), submission.getCode(), submission.getLanguage(), problem.getTestCases());

        return savedSubmission;
    }
}