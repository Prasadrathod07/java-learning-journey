package com.example.demo;

import com.example.demo.dependencyinjectionandioc.Car;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(DemoApplication.class, args);

		System.out.println("Start");


		//dependency injection
//		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
//		Car myCar = context.getBean(Car.class);
//		myCar.drive();


		//without spring how we was creating object
//		HelloController controller = new HelloController();
//		String s = controller.hello();
//		System.out.println(s);
	}



}
