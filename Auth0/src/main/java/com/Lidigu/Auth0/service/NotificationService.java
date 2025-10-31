package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.User;

public interface NotificationService {
    void sendEmail(String to, String subject, String body);
    void notifyOwnerOfFoundItem(User owner, String itemName, String finderName, String finderContact, String message);

}
