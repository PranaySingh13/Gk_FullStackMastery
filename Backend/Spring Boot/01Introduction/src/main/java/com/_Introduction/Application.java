package com._Introduction;

import com._Introduction._01_IOC.withSpring.NotificationService2;
import com._Introduction._01_IOC.withoutSpring.NotificationService1;
import com._Introduction._03_beans.create.AppConfig;
import com._Introduction._03_beans.create.Student;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext applicationContext = SpringApplication.run(Application.class, args);

        NotificationService1 notificationService1 = new NotificationService1();
        notificationService1.sendNotification();

        NotificationService2 notificationService2 = applicationContext.getBean(NotificationService2.class);
        notificationService2.sendNotification();

        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();

        ApplicationContext context =
                new AnnotationConfigApplicationContext(
                        AppConfig.class
                );
    }
}