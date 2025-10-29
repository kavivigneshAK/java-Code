package com.codingarena.platform.repository;

import com.codingarena.platform.model.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProblemRepository extends JpaRepository<Problem, Long> {

    // Custom query to support filtering the problem bank
    List<Problem> findByDifficulty(String difficulty);
}