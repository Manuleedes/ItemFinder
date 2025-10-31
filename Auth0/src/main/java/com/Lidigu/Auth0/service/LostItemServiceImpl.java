package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.LostItem;
import com.Lidigu.Auth0.entity.LostItemStatus;
import com.Lidigu.Auth0.entity.Role;
import com.Lidigu.Auth0.entity.User;
import com.Lidigu.Auth0.repository.LostItemRepository;
import com.Lidigu.Auth0.repository.UserRepository;
import com.Lidigu.Auth0.utility.Jwt;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LostItemServiceImpl implements LostItemService{
    private final LostItemRepository lostItemRepository;
    private final UserRepository userRepository;
    private final Jwt jwtService;

    private String extractEmailFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new SecurityException("Missing or invalid Authorization header");
        }
        String token = authHeader.substring(7);
        return jwtService.extractUsername(token);
    }

    @Override
    public ResponseEntity<?> createLostItem(LostItem lostItem, HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User user = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        lostItem.setPostedBy(user);
        lostItem.setStatus(LostItemStatus.PENDING);
        return ResponseEntity.ok(lostItemRepository.save(lostItem));
    }

    @Override
    public ResponseEntity<?> getMyLostItems(HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User user = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<LostItem> items = lostItemRepository.findByPostedBy(user);
        return ResponseEntity.ok(items);
    }

    @Override
    public ResponseEntity<?> getAllLostItems() {
        return ResponseEntity.ok(lostItemRepository.findAll());
    }

    @Override
    public ResponseEntity<?> updateLostItem(Long id, LostItem updatedItem, HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User currentUser = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LostItem item = lostItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (item.getPostedBy().getId() != currentUser.getId()
                && currentUser.getRole() != Role.ADMIN) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied");
        }
        if (updatedItem.getItemName() != null)
            item.setItemName(updatedItem.getItemName());
        if (updatedItem.getDescription() != null)
            item.setDescription(updatedItem.getDescription());
        if (updatedItem.getLocationFound() != null)
            item.setLocationFound(updatedItem.getLocationFound());
        if (updatedItem.getContactInfo() != null)
            item.setContactInfo(updatedItem.getContactInfo());

        return ResponseEntity.ok(lostItemRepository.save(item));
    }

    @Override
    public ResponseEntity<?> deleteLostItem(Long id, HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User currentUser = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        LostItem item = lostItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (item.getPostedBy().getId() != currentUser.getId()
                && currentUser.getRole() != Role.ADMIN) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied");
        }
        lostItemRepository.delete(item);
        return ResponseEntity.ok("Item deleted successfully");
    }
    @Override
    public ResponseEntity<?> approveLostItem(Long id) {
        LostItem item = lostItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));
        item.setStatus(LostItemStatus.APPROVED);
        lostItemRepository.save(item);
        return ResponseEntity.ok("Item approved");
    }
}