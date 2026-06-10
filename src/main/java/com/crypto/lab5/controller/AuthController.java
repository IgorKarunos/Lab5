package com.crypto.lab5.controller;

import com.crypto.lab5.dto.LoginRequest;
import com.crypto.lab5.dto.LoginResponse;
import com.crypto.lab5.dto.RegisterRequest;
import com.crypto.lab5.dto.UserStatus;
import com.crypto.lab5.service.HashChainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final HashChainService hashChainService;

    @PostMapping("/register")
    public ResponseEntity<UserStatus> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(hashChainService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(hashChainService.login(request));
    }

    @GetMapping("/status/{username}")
    public ResponseEntity<UserStatus> getStatus(@PathVariable String username) {
        return ResponseEntity.ok(hashChainService.getStatus(username));
    }
}
