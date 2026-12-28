package com._Introduction._02_DI.FieldInjectioon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car3 {

    @Autowired
    private Engine3 engine;
}
