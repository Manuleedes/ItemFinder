package com.Lidigu.Auth0.repository;

import com.Lidigu.Auth0.entity.LostItem;
import com.Lidigu.Auth0.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LostItemRepository extends JpaRepository<LostItem, Long> {
    List<LostItem> findByPostedBy(User user);
}