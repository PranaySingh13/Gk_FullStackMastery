package com._Introduction._02_DI.ConstructorInjection;

import org.springframework.stereotype.Component;

//Dependencies are supplied through the class constructor.
@Component
public class Car1 {

    private final Engine1 engine;

    public Car1(Engine1 engine) {
        this.engine = engine;
    }
}
//Spring automatically injects the Engine bean.Immutable and Recommended
