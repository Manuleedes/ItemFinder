package com.Lidigu.Auth0.controller;

import com.Lidigu.Auth0.entity.User;
import com.Lidigu.Auth0.service.ProfileService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> getMyProfile(HttpServletRequest request) {
        return profileService.getMyProfile(request);
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> updateMyProfile(@RequestBody User updatedUser, HttpServletRequest request) {
        return profileService.updateMyProfile(updatedUser, request);
    }

    @GetMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getUserProfileByAdmin(@PathVariable Long id) {
        return profileService.getUserProfileByAdmin(id);
    }

    @PutMapping("/users/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateUserProfileByAdmin(@PathVariable Long id, @RequestBody User updatedUser) {
        return profileService.updateUserProfileByAdmin(id, updatedUser);
    }
}