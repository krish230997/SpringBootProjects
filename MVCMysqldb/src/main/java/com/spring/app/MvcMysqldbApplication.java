package com.spring.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MvcMysqldbApplication {

	public static void main(String[] args) {
		SpringApplication.run(MvcMysqldbApplication.class, args);
		System.out.println("Application started");
	}

}
