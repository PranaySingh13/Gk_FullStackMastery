package com._Introduction._01_IOC.withSpring;

import org.springframework.stereotype.Component;

@Component
public class EmailService2 {

    public void sendEmail() {
        System.out.println("Send Email 2");
    }
}
