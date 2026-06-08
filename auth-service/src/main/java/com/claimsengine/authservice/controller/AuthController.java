package com.claimsengine.authservice.controller;

import com.claimsengine.authservice.dto.AuthResponseDTO;
import com.claimsengine.authservice.dto.LoginRequestDTO;
import com.claimsengine.authservice.dto.RegisterRequestDTO;
import com.claimsengine.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequestDTO request) {
        authService.registerUser(request);
        return new ResponseEntity<>("User registration successful", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO request) {
        AuthResponseDTO response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}