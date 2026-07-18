package com.prospera.finance.auth.service;

import com.prospera.finance.auth.dto.LoginRequest;
import com.prospera.finance.auth.dto.LoginResponse;
import com.prospera.finance.user.entity.User;
import com.prospera.finance.user.repository.UserRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.prospera.finance.auth.jwt.JwtService;

@Service
public class AuthenticationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    public AuthenticationService(
        UserRepository userRepository,
        PasswordEncoder passwordEncoder,
        JwtService jwtService,
        AuthenticationManager authenticationManager) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
    this.jwtService = jwtService;
    this.authenticationManager = authenticationManager;
}

    public LoginResponse login(LoginRequest request) {

    // Authenticate the user
    authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()
            )
    );

    // Fetch the authenticated user
    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

    // Generate JWT
    String token = jwtService.generateToken(user.getEmail());

    // Return response
    return new LoginResponse(
            token,
            "Login successful"
    );
}
}