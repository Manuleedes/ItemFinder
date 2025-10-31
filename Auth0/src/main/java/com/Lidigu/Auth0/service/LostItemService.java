package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.LostItem;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

public interface LostItemService {
    ResponseEntity<?> createLostItem(LostItem lostItem, HttpServletRequest request);
    ResponseEntity<?> getMyLostItems(HttpServletRequest request);
    ResponseEntity<?> getAllLostItems();
    ResponseEntity<?> updateLostItem(Long id, LostItem updatedItem, HttpServletRequest request);
    ResponseEntity<?> deleteLostItem(Long id, HttpServletRequest request);
    ResponseEntity<?> approveLostItem(Long id);

}
