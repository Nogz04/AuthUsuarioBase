package com.software1.controller;

import com.software1.dto.request.LoginRequest;
import com.software1.dto.request.UsuarioRequest;
import com.software1.dto.response.LoginResponse;
import com.software1.dto.response.UsuarioResponse;
import com.software1.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest data) {
        var response = authService.login(data);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/registrar")
    public ResponseEntity<UsuarioResponse> registrar(@RequestBody @Valid UsuarioRequest data) {
        var response = authService.registrar(data);
        return ResponseEntity.ok(response);
    }
}