package com.financialcontrol.auth;

import com.financialcontrol.security.AuthUtils;
import com.financialcontrol.user.UserRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepository;

    public AuthController(AuthService authService, UserRepository userRepository) {
        this.authService = authService;
        this.userRepository = userRepository;
    }

    @PostMapping("/auth/register")
    public AuthDtos.AuthResponse register(@RequestBody @Valid AuthDtos.RegisterRequest request) { return authService.register(request); }
    @PostMapping("/auth/login")
    public AuthDtos.AuthResponse login(@RequestBody @Valid AuthDtos.LoginRequest request) { return authService.login(request); }
    @GetMapping("/me")
    public Object me() { return userRepository.findById(AuthUtils.userId()).orElseThrow(); }
}
