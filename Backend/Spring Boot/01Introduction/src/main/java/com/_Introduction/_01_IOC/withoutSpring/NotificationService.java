package com._Introduction.withoutSpring;

//Tightly Coupled
public class NotificationService {

    EmailService emailService = new EmailService();

    public void sendNotification() {
        emailService.sendEmail();
    }

    // NotificationService creates its own dependency. This creates tight coupling that is creating
    // own dependencies with new.
    // Here, the NotificationService class is responsible for creating the EmailService object.
    // The control is with the developer/application code.
}