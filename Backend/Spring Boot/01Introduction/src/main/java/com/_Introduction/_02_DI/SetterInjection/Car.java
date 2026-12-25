package com._Introduction._02_DI.SetterInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    private Engine engine;

    @Autowired
    private void setEngine(Engine engine) {
        this.engine = engine;
    }
}
