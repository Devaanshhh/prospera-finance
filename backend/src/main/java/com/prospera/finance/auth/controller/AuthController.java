package com.prospera.finance.auth.controller;

import com.prospera.finance.auth.dto.LoginRequest;
import com.prospera.finance.auth.dto.LoginResponse;
import com.prospera.finance.auth.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        return ResponseEntity.ok(authenticationService.login(request));

    }

}