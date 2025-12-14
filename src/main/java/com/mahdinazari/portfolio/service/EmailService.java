package com.mahdinazari.portfolio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendEmail(String to, String subject, String body) {
        if (fromEmail == null || fromEmail.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "From-Email (spring.mail.username) is not configured correctly. Value was: '" + fromEmail + "'");
        }

        String cleanFromEmail = fromEmail.trim();
        // Basic check to ensure it looks like an email (contains @)
        if (!cleanFromEmail.contains("@")) {
            System.out.println("WARNING: 'spring.mail.username' (" + cleanFromEmail
                    + ") does not appear to be a full email address.");
        }

        System.out.println("Attempting to send email FROM: '" + cleanFromEmail + "' TO: '" + to + "'");

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(cleanFromEmail);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}
