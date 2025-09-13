package com.spring.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MappingApplication {
	@Autowired
	StudentRepo repo;

	public static void main(String[] args) {
		SpringApplication.run(MappingApplication.class, args);
		System.out.println("Application Started");
		
		
	}

}
