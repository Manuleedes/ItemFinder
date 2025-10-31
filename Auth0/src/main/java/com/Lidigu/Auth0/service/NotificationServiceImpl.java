package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.User;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final JavaMailSender mailSender;

    @Override
    public void sendEmail(String to, String subject, String body) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, true);
            mailSender.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email: " + e.getMessage(), e);
        }
    }

    @Override
    public void notifyOwnerOfFoundItem(User owner, String itemName, String finderName, String finderContact, String message) {
        String subject = " Someone reported finding your lost item!";
        String body = String.format("""
                <h3>Hello %s,</h3>
                <p>Good news! Someone has reported finding your lost item:</p>
                <p><b>Item:</b> %s</p>
                <p><b>Finder:</b> %s</p>
                <p><b>Contact:</b> %s</p>
                <p><b>Message:</b> %s</p>
                <hr/>
                <p>You can view this report on your Lost & Found dashboard.</p>
                <p>Best regards,<br/>Lost & Found Support Team</p>
                """, owner.getFirstName(), itemName, finderName, finderContact, message);

        sendEmail(owner.getEmailId(), subject, body);
    }
}