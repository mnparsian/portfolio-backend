package com.mahdinazari.portfolio.controller;

import com.mahdinazari.portfolio.dto.ContactRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@Slf4j
public class ContactController {

    private final com.mahdinazari.portfolio.service.EmailService emailService;

    @Value("${app.contact.recipient}")
    private String recipientEmail;

    public ContactController(com.mahdinazari.portfolio.service.EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> submitContactForm(@Valid @RequestBody ContactRequest request) {
        log.info("Received contact form submission from: {}", request.getEmail());

        try {
            String subject = "New Portfolio Message from " + request.getName();
            String body = "Name: " + request.getName() + "\n" +
                    "Email: " + request.getEmail() + "\n\n" +
                    "Message:\n" + request.getMessage();

            emailService.sendEmail(recipientEmail, subject, body);

            log.info("Email sent successfully to {}", recipientEmail);
        } catch (Exception e) {
            log.error("Error sending email", e);
        }

        Map<String, String> response = new HashMap<>();
        response.put("message", "Message received successfully!");

        return ResponseEntity.ok(response);
    }
}
