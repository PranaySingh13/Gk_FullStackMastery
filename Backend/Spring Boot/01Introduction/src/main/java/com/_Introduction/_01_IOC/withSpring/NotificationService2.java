package com._Introduction._01_IOC.withSpring;

import org.springframework.stereotype.Component;

// Loosely Coupled
@Component
public class NotificationService2 {
    private final EmailService2 emailService;

    public NotificationService2(EmailService2 emailService) {
        this.emailService = emailService;
    }

    public void sendNotification() {
        emailService.sendEmail();
    }
}

//Spring automatically creates and injects the required dependency.
//This is called Dependency Injection (DI).Spring creates both objects and manages their relationship.
