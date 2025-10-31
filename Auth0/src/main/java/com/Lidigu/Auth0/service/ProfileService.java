package com.Lidigu.Auth0.service;



import com.Lidigu.Auth0.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

public interface ProfileService {

    String extractEmailFromRequest(HttpServletRequest request);
    ResponseEntity<?> getMyProfile(HttpServletRequest request);
    ResponseEntity<?> updateMyProfile(User updatedUser, HttpServletRequest request);
    ResponseEntity<?> getUserProfileByAdmin(Long id);
    ResponseEntity<?> updateUserProfileByAdmin(Long id, User updatedUser);
}
