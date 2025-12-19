package com.example.demo.controller;

import com.example.demo.security.jwt.JwtService;
import com.example.demo.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserService userService;

    public AuthController(AuthenticationManager authManager,
                          JwtService jwtService,
                          UserService userService) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, String> body) {

        String name = body.get("name");
        String email = body.get("email");
        String password = body.get("password");
        String address = body.get("address");
        String photoUri = body.get("photoUri"); // puede venir null

        if (email == null || password == null ||
                email.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Email y password son requeridos");
        }

        userService.register(
                name,
                email,
                password,
                address,
                photoUri
        );

        return Map.of("message", "Usuario registrado correctamente");
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {

        // Usamos email como "username" para autenticación
        String email = body.get("email");
        String password = body.get("password");

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, password)
        );

        if (auth.isAuthenticated()) {
            String token = jwtService.generateToken(email);
            return Map.of("token", token);
        }

        throw new RuntimeException("Credenciales inválidas");
    }
}
