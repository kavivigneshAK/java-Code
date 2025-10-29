package com.codingarena.platform.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    // Validates that the username field is not empty or null
    @NotBlank(message = "Username cannot be blank")
    private String username;

    // Validates that the password field is not empty or null
    @NotBlank(message = "Password cannot be blank")
    private String password;
}
