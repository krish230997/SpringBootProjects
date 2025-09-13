package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	@Autowired
	StudentService st_service;
	
	@Autowired
	LaptopService lap_service;
	
	
	@PostMapping("addStud")
	public Student addStudent(@RequestBody Student st) {
		return st_service.addStudent(st);
	}
	
	@PostMapping("addStud2")
	public List<Student> addStudents(@RequestBody List<Student> st) {
		return st_service.addStudents(st);
	}
	
	
	
	
	@PostMapping("addLap")
	public Laptop addLaptop(@RequestBody Laptop lp) {
		return lap_service.addLaptop(lp);
	
	}
	
	

	@PostMapping("addLap2")
	public List<Laptop> addLaptops(@RequestBody List<Laptop> lp) {
		return lap_service.addLaptops(lp);
	
	}
	
	
	
	

}
