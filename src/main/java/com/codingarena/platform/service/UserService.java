package com.codingarena.platform.service;

// UserService.java - Top of the file

import com.codingarena.platform.model.User;
import com.codingarena.platform.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.List;
import java.util.Optional; // <-- Only these standard imports are required. <-- CRITICAL: ADDED IMPORT

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Implementation for Spring Security
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        // Convert application User to Spring Security UserDetails
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                // Roles must be prefixed with "ROLE_" in Spring Security
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }

    // Business Logic for Registration
    public User registerNewUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalStateException("Username is already in use.");
        }

        // 1. Hash the password before saving (CRITICAL SECURITY STEP)
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 2. Assign default role
        Role Role = null;
        user.setRole(Role);

        // 3. Save to database
        return userRepository.save(user);
    }

    /**
     * Helper method used by AuthController to check if a user exists during login attempt.
     */
    public Optional<User> findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
