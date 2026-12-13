package com.example.todo_api.controller;

import com.example.todo_api.model.AppUser;
import com.example.todo_api.model.RevokedToken;
import com.example.todo_api.repository.AppUserRepository;
import com.example.todo_api.repository.RevokedTokenRepository;
import com.example.todo_api.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository userRepository;
    private final RevokedTokenRepository revokedTokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(
            AppUserRepository userRepository,
            RevokedTokenRepository revokedTokenRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.userRepository = userRepository;
        this.revokedTokenRepository = revokedTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public record AuthRequest(String username, String password) {}

    @PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(@RequestBody AuthRequest request) {
        if (request.username() == null || request.username().trim().isEmpty()
                || request.password() == null || request.password().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Kailangan ang username at password."));
        }

        String cleanUsername = request.username().trim();
        if (userRepository.findByUsername(cleanUsername).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Ginagamit na ang username na iyan."));
        }

        AppUser user = new AppUser();
        user.setUsername(cleanUsername);
        user.setPassword(passwordEncoder.encode(request.password()));
        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Matagumpay na na-register ang user."));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody AuthRequest request) {
        if (request.username() == null || request.password() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Maling username o password."));
        }

        AppUser user = userRepository.findByUsername(request.username().trim()).orElse(null);

        if (user == null || !passwordEncoder.matches(request.password(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Maling username o password."));
        }

        String token = jwtService.issueToken(user.getUsername());
        return ResponseEntity.ok(Map.of(
                "token", token,
                "message", "Logged In successfully!"
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(
            @RequestHeader(value = "Authorization", required = false) String authHeader
    ) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Walang Bearer token sa Authorization header."));
        }

        String token = authHeader.substring(7);

        if (!jwtService.isTokenValid(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid o expired na ang token."));
        }

        if (!revokedTokenRepository.existsByToken(token)) {
            RevokedToken revoked = new RevokedToken();
            revoked.setToken(token);
            revoked.setExpiresAt(jwtService.extractExpiration(token));
            revokedTokenRepository.save(revoked);
        }

        return ResponseEntity.ok(Map.of("message", "Matagumpay na naka-logout."));
    }
}
