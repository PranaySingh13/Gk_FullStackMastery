package com._Introduction._02_DI.ConstructorInjection;

import org.springframework.stereotype.Component;

//Dependencies are supplied through the class constructor.
@Component
public class Car {

    private final Engine engine;

    public Car(Engine engine) {
        this.engine = engine;
    }
}
//Spring automatically injects the Engine bean.Immutable and Recommended
