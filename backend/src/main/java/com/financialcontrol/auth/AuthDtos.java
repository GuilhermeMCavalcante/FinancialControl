package com.financialcontrol.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AuthDtos {
    public record RegisterRequest(@NotBlank String name, @Email String email, @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres") String password) {}
    public record LoginRequest(@Email String email, @NotBlank String password) {}
    public record AuthResponse(String token, String name, String email, String role) {}
}
