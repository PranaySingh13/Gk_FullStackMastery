package com._Introduction._01_IOC.withoutSpring;

//Tightly Coupled
public class NotificationService1 {

    EmailService1 emailService = new EmailService1();

    public void sendNotification() {
        emailService.sendEmail();
    }

    // NotificationService creates its own dependency. This creates tight coupling that is creating
    // own dependencies with new.
    // Here, the NotificationService class is responsible for creating the EmailService object.
    // The control is with the developer/application code.
}