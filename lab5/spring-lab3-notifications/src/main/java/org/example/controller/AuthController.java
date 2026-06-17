package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.RegisterRequest;
import org.example.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.authentication.BadCredentialsException;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Пользователь успешно зарегистрирован");
        response.put("email", request.getEmail());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("/register/admin")
    public ResponseEntity<Map<String, String>> registerAdmin(@Valid @RequestBody RegisterRequest request) {
        authService.registerAdmin(request);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Администратор успешно зарегистрирован");
        response.put("email", request.getEmail());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}