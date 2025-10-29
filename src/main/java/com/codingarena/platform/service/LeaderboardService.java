package com.codingarena.platform.service;

import com.codingarena.platform.dto.LeaderboardEntry;
import com.codingarena.platform.model.Submission;
import com.codingarena.platform.model.User;
import com.codingarena.platform.repository.SubmissionRepository;
import com.codingarena.platform.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class LeaderboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SubmissionRepository submissionRepository;

    /**
     * Calculates and returns the complete ranked leaderboard.
     * Logic: Rank based primarily on total score, then by problems solved.
     */
    @Transactional
    public List<LeaderboardEntry> generateLeaderboard() {
        // 1. Fetch all users and submissions
        List<User> users = userRepository.findAll();
        List<Submission> allSubmissions = submissionRepository.findAll();

        // 2. Group submissions by user for metric calculation
        var userMetrics = allSubmissions.stream()
                .collect(Collectors.groupingBy(Submission::getUser,
                        Collectors.teeing(
                                // Metric 1: Total Score (e.g., sum of highest score for each problem)
                                Collectors.summingDouble(Submission::getScore),
                                // Metric 2: Problems Solved (distinct problems with status "Accepted")
                                Collectors.mapping(s -> "Accepted".equals(s.getStatus()) ? s.getProblem().getId() : null,
                                        Collectors.filtering(id -> id != null, Collectors.toSet())),
                                (totalScore, solvedSet) -> new Object[]{totalScore, solvedSet.size()}
                        )
                ));

        // 3. Convert metrics to LeaderboardEntry list
        List<LeaderboardEntry> entries = users.stream()
                .map(user -> {
                    Object[] metrics = userMetrics.getOrDefault(user, new Object[]{0.0, 0});
                    Double totalScore = (Double) metrics[0];
                    Integer problemsSolved = (Integer) metrics[1];

                    return new LeaderboardEntry(
                            user.getUsername(),
                            0L, // Rank calculated later
                            problemsSolved,
                            totalScore,
                            0.0 // Accuracy calculation simplified for brevity
                    );
                })
                // 4. Sort: Highest Total Score first, then most Problems Solved
                .sorted(Comparator
                        .comparing(LeaderboardEntry::getTotalScore, Comparator.reverseOrder())
                        .thenComparing(LeaderboardEntry::getProblemsSolved, Comparator.reverseOrder()))
                .collect(Collectors.toList());

        // 5. Assign Ranks
        AtomicLong rankCounter = new AtomicLong(1);
        entries.forEach(entry -> entry.setRank(rankCounter.getAndIncrement()));

        return entries;
    }
}