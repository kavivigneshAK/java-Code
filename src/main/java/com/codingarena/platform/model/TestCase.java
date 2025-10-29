package com.codingarena.platform.model;

import com.fasterxml.jackson.annotation.JsonIgnore; // <--- NEW IMPORT
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class TestCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Input provided to the user's code
    @Lob
    private String input;

    // The output the user's code MUST produce
    @Lob
    private String expectedOutput;

    // True if this test case is visible to the user as an example
    private boolean isExample;

    @JsonIgnore // <--- IDHU DHAAN MUKKIYAM!
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    private Problem problem;
}
