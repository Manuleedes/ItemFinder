package com.Lidigu.Auth0.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class FoundReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;
    private String location;
    private String contactInfo;

    private LocalDateTime dateReported = LocalDateTime.now();


    @ManyToOne(fetch = FetchType.LAZY)
    private User finder;

    @ManyToOne(fetch = FetchType.LAZY)
    private LostItem lostItem;

    @Enumerated(EnumType.STRING)
    private FoundReportStatus status = FoundReportStatus.PENDING;

}