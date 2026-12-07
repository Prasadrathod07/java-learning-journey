package com.example.demo.dependencyinjectionandioc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
    // @Autowired tells spring : find the engine object you created and connect it here
    @Autowired
    private Engine engine;

    public void drive(){
        engine.start();
        System.out.println("Car is moving");
    }
}
