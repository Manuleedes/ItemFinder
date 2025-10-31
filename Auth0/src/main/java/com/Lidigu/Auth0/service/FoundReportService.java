package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.FoundReport;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

public interface FoundReportService {

    ResponseEntity<?> createFoundReport(Long lostItemId, FoundReport report, HttpServletRequest request);
    ResponseEntity<?> getReportsForMyLostItem(Long lostItemId, HttpServletRequest request);
    ResponseEntity<?> getMyReports(HttpServletRequest request);
    ResponseEntity<?> verifyReport(Long reportId);
    ResponseEntity<?> markResolved(Long reportId);

}
