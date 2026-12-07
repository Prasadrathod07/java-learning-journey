package com.example.demo.dependencyinjectionandioc;

import org.springframework.stereotype.Component;
// Component tells spring : please create and manage object of this class for us
@Component
public class Engine {
    public void start(){
        System.out.println("Engine is started,..");
    }
}
