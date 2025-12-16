package com.Project.College.Bus.Tracking.System.service;

import com.Project.College.Bus.Tracking.System.dto.AuthRequest;
import com.Project.College.Bus.Tracking.System.dto.AuthResponse;
import com.Project.College.Bus.Tracking.System.dto.RegisterRequest;
import com.Project.College.Bus.Tracking.System.model.User;
import com.Project.College.Bus.Tracking.System.repository.UserRepository;
import com.Project.College.Bus.Tracking.System.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        var user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();
        userRepository.save(user);
        var jwtToken = jwtTokenProvider.generateToken(user);
        return AuthResponse.builder()
                .token(jwtToken)
                .build();
    }

    public AuthResponse authenticate(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()));
        var user = userRepository.findByUsername(request.getUsername())
                .orElseThrow();
        var jwtToken = jwtTokenProvider.generateToken(user);
        return AuthResponse.builder()
                .token(jwtToken)
                .build();
    }
}
