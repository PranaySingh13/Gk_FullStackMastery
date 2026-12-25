package com._Introduction.withSpring;

import org.springframework.stereotype.Component;

@Component
public class EmailService {

    public void sendEmail() {
        System.out.println("Send Email");
    }
}
