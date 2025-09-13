package com.spring.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.spring.app.model.Student;

@SpringBootApplication
public class LombokProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(LombokProjectApplication.class, args);
		Student s=new Student();
		
	}

}
