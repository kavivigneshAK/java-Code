package com.codingarena.platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration; // <-- NEW IMPORT
import java.util.Arrays; // <-- NEW IMPORT

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 🛑 ADD CORS CONFIGURATION HERE
                .cors(cors -> cors.configurationSource(request -> {
                    CorsConfiguration config = new CorsConfiguration();
                    // Allow all origins (for local development/file:// access)
                    config.setAllowedOrigins(Arrays.asList("*"));
                    config.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                    config.setAllowedHeaders(Arrays.asList("*"));
                    config.setAllowCredentials(true);
                    return config;
                }))

                .csrf(AbstractHttpConfigurer::disable)
                // 🛡️ AUTHORIZATION RULES
                .authorizeHttpRequests(auth -> auth
                        // Allow ALL users to access the homepage, auth endpoints, and webSockets.
                        .requestMatchers("/", "/index.html", "/api/auth/**", "/ws-editor/**").permitAll()
                        // Role-based authorization
                        .requestMatchers("/api/problems/admin/**").hasRole("MENTOR")
                        // All other requests must be authenticated
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}
