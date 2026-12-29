package com._Introduction._03_beans.lifeCycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

//1. Bean Instantiation
@Component
public class Student1 {

    private final Address address;

    //2. Dependency Injection
    public Student1(Address address) {
        this.address = address;
        System.out.println("1. Student Constructor Called");
        System.out.println("2. Student Object Created");
    }

    //3. Bean Initialized
    @PostConstruct
    public void init() {
        System.out.println("Bean initialized");
    }

    //4. Bean Destruction
    @PreDestroy
    public void destroy() {
        System.out.println("Bean destroyed");
    }
}
