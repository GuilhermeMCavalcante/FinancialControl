package com.financialcontrol.auth;

import com.financialcontrol.common.ApiException;
import com.financialcontrol.security.JwtService;
import com.financialcontrol.user.Role;
import com.financialcontrol.user.User;
import com.financialcontrol.user.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest req) {
        if (userRepository.findByEmail(req.email()).isPresent()) throw new ApiException("Email já cadastrado");
        User u = new User();
        u.setName(req.name());
        u.setEmail(req.email());
        u.setPasswordHash(passwordEncoder.encode(req.password()));
        u.setRole(Role.USER);
        userRepository.save(u);
        return response(u);
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest req) {
        User u = userRepository.findByEmail(req.email()).orElseThrow(() -> new ApiException("Credenciais inválidas"));
        if (!passwordEncoder.matches(req.password(), u.getPasswordHash())) throw new ApiException("Credenciais inválidas");
        return response(u);
    }

    private AuthDtos.AuthResponse response(User u) {
        String token = jwtService.generate(u.getId(), u.getRole().name());
        return new AuthDtos.AuthResponse(token, u.getName(), u.getEmail(), u.getRole().name());
    }
}
