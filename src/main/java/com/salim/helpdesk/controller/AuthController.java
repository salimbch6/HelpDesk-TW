package com.salim.helpdesk.controller;

import com.salim.helpdesk.dto.request.LoginRequest;
import com.salim.helpdesk.dto.request.RegisterRequest;
import com.salim.helpdesk.dto.response.AuthResponse;
import com.salim.helpdesk.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.salim.helpdesk.config.security.jwt.JwtUtils;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        userService.register(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(new AuthResponse("User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

        userService.login(request.getEmail(), request.getPassword());

        String token = jwtUtils.generateToken(request.getEmail());

        return ResponseEntity.ok(new AuthResponse(token));
    }

}
