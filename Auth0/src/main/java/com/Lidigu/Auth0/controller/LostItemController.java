package com.Lidigu.Auth0.controller;


import com.Lidigu.Auth0.entity.LostItem;
import com.Lidigu.Auth0.service.LostItemService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/lost-items")
@RequiredArgsConstructor
public class LostItemController {

    private final LostItemService lostItemService;

    @PostMapping
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> createLostItem(@RequestBody LostItem lostItem, HttpServletRequest request) {
        return lostItemService.createLostItem(lostItem, request);
    }

    @GetMapping("/myItems")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> getMyLostItems(HttpServletRequest request) {
        return lostItemService.getMyLostItems(request);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getAllLostItems() {
        return lostItemService.getAllLostItems();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> updateLostItem(@PathVariable Long id, @RequestBody LostItem lostItem, HttpServletRequest request) {
        return lostItemService.updateLostItem(id, lostItem, request);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> deleteLostItem(@PathVariable Long id, HttpServletRequest request) {
        return lostItemService.deleteLostItem(id, request);
    }

    @PutMapping("/approve/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> approveLostItem(@PathVariable Long id) {
        return lostItemService.approveLostItem(id);
    }
}
