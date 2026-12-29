package com._Introduction._03_beans.lifeCycle;

import org.springframework.stereotype.Component;

@Component
public class Address {

    public Address(){
        System.out.println("1. Address Constructor Called");
    }
}
