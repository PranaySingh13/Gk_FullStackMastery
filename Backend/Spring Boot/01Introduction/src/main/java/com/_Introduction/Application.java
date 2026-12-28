package com._Introduction;

import com._Introduction._01_IOC.withSpring.NotificationService2;
import com._Introduction._01_IOC.withoutSpring.NotificationService1;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Application.class, args);

        NotificationService1 notificationService1 = new NotificationService1();
        notificationService1.sendNotification();

        NotificationService2 notificationService2 = applicationContext.getBean(NotificationService2.class);
        notificationService2.sendNotification();
    }
}