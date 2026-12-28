package com._Introduction._02_DI.SetterInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car2 {

    private Engine2 engine;

    @Autowired
    private void setEngine(Engine2 engine) {
        this.engine = engine;
    }
}
