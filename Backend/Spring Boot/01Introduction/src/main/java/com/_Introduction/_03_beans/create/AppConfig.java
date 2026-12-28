package com._Introduction._03_beans.create;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student getStudent() {
        return new Student();
    }

    //Used on a method inside a configuration class to explicitly register an object as a Spring Bean.
    //Useful for third-party classes and custom object creation

    //ObjectMapper is a Jackson library class.
    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
