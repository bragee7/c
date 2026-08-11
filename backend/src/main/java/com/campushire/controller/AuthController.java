package com.campushire.controller;

import com.campushire.dto.LoginRequest;
import com.campushire.dto.LoginResponse;
import com.campushire.dto.RegisterRequest;
import com.campushire.dto.RegisterResponse;
import com.campushire.model.entity.User;
import com.campushire.security.JwtService;
import com.campushire.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(
            UserService userService,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        String role = request.getRole() == null || request.getRole().isBlank()
                ? "STUDENT"
                : request.getRole();

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                request.getPassword(),
                role
        );

        User saved = userService.register(user);

        RegisterResponse response = new RegisterResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getRole()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {

        User user = userService.findByEmail(request.getEmail()).orElse(null);

        if (user == null ||
                !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole());

        LoginResponse response = new LoginResponse(
                token,
                user.getEmail(),
                user.getName(),
                user.getRole()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/test")
    public String test() {
        return "Auth API is working";
    }
}