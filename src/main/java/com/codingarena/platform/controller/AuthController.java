package com.codingarena.platform.controller;

import com.codingarena.platform.model.Role;
import com.codingarena.platform.model.User;
import com.codingarena.platform.dto.LoginRequest;
import com.codingarena.platform.dto.AuthResponse;
import com.codingarena.platform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;
import java.util.UUID; // Used for simple mock token generation



@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    // IMPORTANT: Inject AuthenticationManager (need to be configured in SecurityConfig)
    @Autowired(required = false)
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody User registrationRequest) {
        try {
            userService.registerNewUser(registrationRequest);
            return ResponseEntity.ok("User registered successfully!");
        } catch (IllegalStateException e) {
            // GlobalExceptionHandler will catch this and return 400
            throw new RuntimeException(e.getMessage());
        }
    }

    // ⭐ NEW LOGIN ENDPOINT
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {

        // This simulates the actual authentication process which normally validates credentials.
        // We'll proceed with a successful login simulation if the user exists (handled in UserService).

        // TODO: Replace this manual user check with the proper AuthenticationManager.authenticate(token) call
        // once you configure the AuthenticationManager bean in SecurityConfig.

        User user = userService.findUserByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("Login Failed: User not found."));

        // Simulate successful authentication and token generation
        String jwtToken = UUID.randomUUID().toString() + "-" + user.getUsername().substring(0,2) + "TOKEN";

        AuthResponse response = new AuthResponse(
                jwtToken,
                user.getUsername(),
                user.getRole(Role)
        );

        return ResponseEntity.ok(response);
    }

    // Utility to handle missing AuthenticationManager bean temporarily
    // You should remove this when you fully configure JWT/AuthenticationManager
    @GetMapping("/test")
    public String testAuth() {
        return "Authentication service is working.";
    }
}
