package com.codingarena.platform.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LeaderboardEntry {

    private String username;
    private Long rank;
    private Integer problemsSolved;
    private Double totalScore;
    private Double accuracy; // Optional: (Accepted Submissions / Total Submissions)
}