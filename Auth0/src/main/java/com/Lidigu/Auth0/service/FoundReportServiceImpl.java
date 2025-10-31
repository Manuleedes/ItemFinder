package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.*;
import com.Lidigu.Auth0.repository.FoundReportRepository;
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
public class FoundReportServiceImpl implements FoundReportService {

    private final FoundReportRepository foundReportRepository;
    private final LostItemRepository lostItemRepository;
    private final UserRepository userRepository;
    private final NotificationService notificationService;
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
    public ResponseEntity<?> createFoundReport(Long lostItemId, FoundReport report, HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User finder = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LostItem item = lostItemRepository.findById(lostItemId)
                .orElseThrow(() -> new RuntimeException("Lost item not found"));

        if (item.getPostedBy().getId() == finder.getId()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("You cannot report your own item as found.");
        }

        report.setFinder(finder);
        report.setLostItem(item);
        report.setStatus(FoundReportStatus.PENDING);
        foundReportRepository.save(report);

        User owner = item.getPostedBy();
        notificationService.notifyOwnerOfFoundItem(
                owner,
                item.getItemName(),
                finder.getFirstName() + " " + finder.getLastName(),
                report.getContactInfo(),
                report.getMessage()
        );

        return ResponseEntity.ok("Report submitted successfully and owner notified!");
    }


    @Override
    public ResponseEntity<?> getReportsForMyLostItem(Long lostItemId, HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User currentUser = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        LostItem item = lostItemRepository.findById(lostItemId)
                .orElseThrow(() -> new RuntimeException("Lost item not found"));

        if (item.getPostedBy().getId() != currentUser.getId()
                && currentUser.getRole() != Role.ADMIN) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied");
        }

        List<FoundReport> reports = foundReportRepository.findByLostItem(item);
        return ResponseEntity.ok(reports);
    }

    @Override
    public ResponseEntity<?> getMyReports(HttpServletRequest request) {
        String email = extractEmailFromRequest(request);
        User finder = userRepository.findByEmailId(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<FoundReport> reports = foundReportRepository.findByFinder(finder);
        return ResponseEntity.ok(reports);
    }

    @Override
    public ResponseEntity<?> verifyReport(Long reportId) {
        FoundReport report = foundReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Report not found"));
        report.setStatus(FoundReportStatus.VERIFIED);
        foundReportRepository.save(report);
        return ResponseEntity.ok("Report verified");
    }

    @Override
    public ResponseEntity<?> markResolved(Long reportId) {
        FoundReport report = foundReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Report not found"));
        report.setStatus(FoundReportStatus.RESOLVED);
        foundReportRepository.save(report);
        return ResponseEntity.ok("Item marked as returned");
    }
}
