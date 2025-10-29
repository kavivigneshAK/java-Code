package com.codingarena.platform.service;

import com.codingarena.platform.model.Submission;
import com.codingarena.platform.model.TestCase;
import com.codingarena.platform.repository.SubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CodeExecutionService {

    @Autowired
    private SubmissionRepository submissionRepository;

    // Use @Async to run this task in a separate thread so the user doesn't wait
    @Async
    public void executeCode(Long submissionId, String code, String language, List<TestCase> testCases) {
        Submission submission = submissionRepository.findById(submissionId).orElse(null);
        if (submission == null) return;

        int passedTests = 0;

        // --- CRITICAL STEP: External Integration ---

        // **This part is a placeholder for external API/microservice call.**
        // 1. Send the 'code', 'language', and 'testCases' to a secure sandboxing environment (e.g., Docker container, JDOODLE API, etc.).
        // 2. The external runner executes the code and returns the output for each test case.

        for (TestCase testCase : testCases) {
            String actualOutput = callExternalCompiler(code, language, testCase.getInput());

            if (actualOutput.trim().equals(testCase.getExpectedOutput().trim())) {
                passedTests++;
            }
        }

        // --- Evaluation and Update ---

        double finalScore = ((double) passedTests / testCases.size()) * 100.0;
        String finalStatus = (passedTests == testCases.size()) ? "Accepted" : "Wrong Answer";

        submission.setScore(finalScore);
        submission.setStatus(finalStatus);
        submissionRepository.save(submission);
    }

    // Placeholder method simulating the call to a secure external compiler
    private String callExternalCompiler(String code, String language, String input) {
        // TODO: Implement logic to make a REST call to a secure execution engine.
        // For a true medium-level project, research "Judge0" or "Piston" APIs.
        // For a simpler implementation, you might use Java's ProcessBuilder, but this is INHERENTLY INSECURE.
        System.out.println("Simulating external compilation/execution...");
        // This is where you'd wait for the result from the external service.
        return "Simulated Output"; // Must match a test case output for successful testing
    }
}