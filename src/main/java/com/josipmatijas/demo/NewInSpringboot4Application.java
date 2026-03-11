package com.josipmatijas.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.service.registry.ImportHttpServices;

@SpringBootApplication
@ImportHttpServices(basePackages = "com.josipmatijas")
public class NewInSpringboot4Application {

	public static void main(String[] args) {
		SpringApplication.run(NewInSpringboot4Application.class, args);
	}

}
