package com.example.demo;

import org.apache.catalina.core.ApplicationContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {
	public static void main(String[] args) {
        ApplicationContext context;
        context = SpringApplication.run(DemoApplication.class, args);

		SpringApplication.run(DemoApplication.class, args);

        // Manually construct object with dependencies
        // Person dave = new Person();
        // dave.setName("Dave");
        // SailBoat bonnieGirl = new SailBoat(dave);

        @Autowired
        SailBoat bonnieGirl = context.getBean(SailBoat.class);
        System.out.println("Endo f program");
	}

}
