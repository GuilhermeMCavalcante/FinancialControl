package com.financialcontrol.auth;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.financialcontrol.security.JwtService;
import com.financialcontrol.security.SecurityConfig;
import com.financialcontrol.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@Import(SecurityConfig.class)
class AuthControllerTest {
    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper mapper;

    @MockBean AuthService authService;
    @MockBean UserRepository userRepository;
    @MockBean JwtService jwtService;
    @MockBean PasswordEncoder passwordEncoder;

    @Test
    void shouldCallRegisterEndpoint() throws Exception {
        Mockito.when(authService.register(Mockito.any())).thenReturn(new AuthDtos.AuthResponse("token", "n", "e@x.com", "USER"));

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(new AuthDtos.RegisterRequest("Nome", "a@b.com", "123456"))))
                .andExpect(status().isOk());
    }
}
