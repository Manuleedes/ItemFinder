package com.Lidigu.Auth0.repository;


import com.Lidigu.Auth0.entity.FoundReport;
import com.Lidigu.Auth0.entity.LostItem;
import com.Lidigu.Auth0.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoundReportRepository extends JpaRepository<FoundReport, Long> {
    List<FoundReport> findByFinder(User finder);
    List<FoundReport> findByLostItem(LostItem lostItem);
}
