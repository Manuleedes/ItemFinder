package com.Lidigu.Auth0.controller;


import com.Lidigu.Auth0.entity.FoundReport;
import com.Lidigu.Auth0.service.FoundReportService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/found-reports")
@RequiredArgsConstructor
public class FoundReportController {

    private final FoundReportService foundReportService;

    @PostMapping("/{lostItemId}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> reportFoundItem(
            @PathVariable Long lostItemId,
            @RequestBody FoundReport report,
            HttpServletRequest request) {
        return foundReportService.createFoundReport(lostItemId, report, request);
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> getMyReports(HttpServletRequest request) {
        return foundReportService.getMyReports(request);
    }

    @GetMapping("/lost-item/{lostItemId}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> getReportsForLostItem(@PathVariable Long lostItemId, HttpServletRequest request) {
        return foundReportService.getReportsForMyLostItem(lostItemId, request);
    }

    @PutMapping("/verify/{reportId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> verifyReport(@PathVariable Long reportId) {
        return foundReportService.verifyReport(reportId);
    }

    @PutMapping("/resolve/{reportId}")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public ResponseEntity<?> markResolved(@PathVariable Long reportId) {
        return foundReportService.markResolved(reportId);
    }
}
