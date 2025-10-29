package com.codingarena.platform.service;

import com.codingarena.platform.model.Problem;
import com.codingarena.platform.repository.ProblemRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProblemService {

    @Autowired
    private ProblemRepository problemRepository;
    @Transactional
    // Retrieve all problems for the list view
    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    // Retrieve a single problem by ID
    public Optional<Problem> getProblemById(Long id) {
        return problemRepository.findById(id);
    }

    // Logic for creating or updating a problem (Requires Mentor/Admin role check, handled in the Controller or through Spring Security)
    public Problem saveProblem(Problem problem) {
        // TODO: Ensure validation (e.g., test cases are not empty)
        return problemRepository.save(problem);
    }

    public void deleteProblem(Long id) {
        problemRepository.deleteById(id);
    }
}