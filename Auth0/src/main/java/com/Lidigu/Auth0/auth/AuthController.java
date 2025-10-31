package com.Lidigu.Auth0.auth;

import com.Lidigu.Auth0.entity.User;
import com.Lidigu.Auth0.request.AuthRequest;
import com.Lidigu.Auth0.request.AuthResponse;
import com.Lidigu.Auth0.service.UserService;
import com.Lidigu.Auth0.utility.Jwt;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final Jwt jwtUtil;
    private final UserService service;



    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmailId(), request.getPassword()));
        if (authentication.isAuthenticated()) {
            String token = jwtUtil.generateToken(request.getEmailId());
            return new AuthResponse(token);
        } else {
            throw new RuntimeException("Invalid login credentials");
        }
    }


    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        service.saveUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

}

