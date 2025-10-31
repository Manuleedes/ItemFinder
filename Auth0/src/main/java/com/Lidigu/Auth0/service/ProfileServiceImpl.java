package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.User;
import com.Lidigu.Auth0.repository.UserRepository;
import com.Lidigu.Auth0.utility.Jwt;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor

public class ProfileServiceImpl implements ProfileService{

    private final UserRepository userRepository;
    private final Jwt jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public String extractEmailFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new SecurityException("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        return jwtService.extractUsername(token);
    }

    @Override
    public ResponseEntity<?> getMyProfile(HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        Optional<User> user = userRepository.findByEmailId(email);
        return user.<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("User not found"));
    }

    @Override
    public ResponseEntity<?> updateMyProfile(User updatedUser, HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User currentUser = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updatedUser.getFirstName() != null)
            currentUser.setFirstName(updatedUser.getFirstName());
        if (updatedUser.getLastName() != null)
            currentUser.setLastName(updatedUser.getLastName());
        if (updatedUser.getEmailId() != null)
            currentUser.setEmailId(updatedUser.getEmailId());
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty())
            currentUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));

        userRepository.save(currentUser);
        return ResponseEntity.ok(currentUser);
    }

    @Override
    public ResponseEntity<?> getUserProfileByAdmin(Long id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<?> updateUserProfileByAdmin(Long id, User updatedUser) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        User existingUser = userOptional.get();

        if (updatedUser.getFirstName() != null)
            existingUser.setFirstName(updatedUser.getFirstName());
        if (updatedUser.getLastName() != null)
            existingUser.setLastName(updatedUser.getLastName());
        if (updatedUser.getEmailId() != null)
            existingUser.setEmailId(updatedUser.getEmailId());
        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty())
            existingUser.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        if (updatedUser.getRole() != null)
            existingUser.setRole(updatedUser.getRole());
        userRepository.save(existingUser);
        return ResponseEntity.ok(existingUser);
    }
}
