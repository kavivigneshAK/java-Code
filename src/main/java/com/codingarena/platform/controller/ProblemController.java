package com.codingarena.platform.controller;

import com.codingarena.platform.model.Problem;
import com.codingarena.platform.service.ProblemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {

    @Autowired
    private ProblemService problemService;

    // GET: /api/problems (Publicly accessible)
    @GetMapping
    public List<Problem> getAllProblems() {
        return problemService.getAllProblems();
    }

    // GET: /api/problems/{id} (Publicly accessible)
    @GetMapping("/{id}")
    public ResponseEntity<Problem> getProblemById(@PathVariable Long id) {
        return problemService.getProblemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: /api/problems/admin (Only accessible to users with ROLE_MENTOR)
    // This demonstrates Spring Security's method-level security (PreAuthorize)
    @PreAuthorize("hasRole('MENTOR')")
    @PostMapping("/admin")
    public Problem createProblem(@RequestBody Problem problem) {
        return problemService.saveProblem(problem);
    }

    // PUT: /api/problems/admin/{id}
    @PreAuthorize("hasRole('MENTOR')")
    @PutMapping("/admin/{id}")
    public ResponseEntity<Problem> updateProblem(@PathVariable Long id, @RequestBody Problem problemDetails) {
        // TODO: Implement logic to find, update fields, and save.
        return ResponseEntity.ok(problemService.saveProblem(problemDetails));
    }

    // DELETE: /api/problems/admin/{id}
    @PreAuthorize("hasRole('MENTOR')")
    @DeleteMapping("/admin/{id}")
    public ResponseEntity<Void> deleteProblem(@PathVariable Long id) {
        problemService.deleteProblem(id);
        return ResponseEntity.noContent().build();
    }
}