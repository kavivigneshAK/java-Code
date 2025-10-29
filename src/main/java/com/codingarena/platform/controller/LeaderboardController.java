package com.codingarena.platform.controller;

import com.codingarena.platform.dto.LeaderboardEntry;
import com.codingarena.platform.service.LeaderboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/leaderboard")
public class LeaderboardController {

    @Autowired
    private LeaderboardService leaderboardService;

    // GET: /api/leaderboard
    @GetMapping
    public List<LeaderboardEntry> getLeaderboard() {
        // Displays rankings and performance metrics
        return leaderboardService.generateLeaderboard();
    }
}