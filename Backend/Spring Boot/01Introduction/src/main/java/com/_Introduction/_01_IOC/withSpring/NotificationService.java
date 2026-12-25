package com._Introduction.withSpring;

import org.springframework.stereotype.Component;

// Loosely Coupled
@Component
public class NotificationService {
    private final EmailService emailService;

    public NotificationService(EmailService emailService) {
        this.emailService = emailService;
    }

    public void sendNotification() {
        emailService.sendEmail();
    }
}

//Spring automatically creates and injects the required dependency.
//This is called Dependency Injection (DI).Spring creates both objects and manages their relationship.
