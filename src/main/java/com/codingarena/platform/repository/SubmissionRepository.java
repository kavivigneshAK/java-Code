package com.codingarena.platform.repository;

import com.codingarena.platform.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    // Find submissions for a specific user and problem
    List<Submission> findByUser_IdAndProblem_IdOrderBySubmissionTimeDesc(Long userId, Long problemId);

    // Find all accepted submissions for leaderboard logic
    List<Submission> findByStatusOrderByScoreDesc(String status);
}
