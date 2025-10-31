package com.Lidigu.Auth0.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class LostItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private String description;
    private String locationFound;
    private String contactInfo;
    private LocalDateTime datePosted = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    private User postedBy;

    @Enumerated(EnumType.STRING)
    private LostItemStatus status = LostItemStatus.PENDING;
}
