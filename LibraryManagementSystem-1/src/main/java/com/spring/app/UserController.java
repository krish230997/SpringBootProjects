package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	
	@Autowired
	UserService service;
   
	@PostMapping("/api1")// creating single resource (single object)
	public User methodA(@RequestBody User obj) {
		
	return service.createA(obj);	
	}
	
	@PostMapping("/api2")// creating list of resources (multiple objects) 
	public List<User> methodB(@RequestBody List<User> obj) {
		
	return service.createB(obj);	
	}
	
	
	
	@GetMapping("/api3/{Id}")//retrieving / reading resource or resources by id
	public User methodC(@PathVariable Integer Id){
		
		return service.readA(Id);
	}
	
	
	@GetMapping("/api4/{Name}")//retrieving / reading resource  or resources by name
	public List<User> methodD(@PathVariable String Name){
		return service.readB(Name);
	}
	
	@GetMapping("/api5")//retrieving / reading list of resources
	public List<User> methodE(){
		
		return service.readC();
	}
	
	
	
	@PutMapping("/api6")//updating resource
	public User methodF(@RequestBody User obj) {
		return service.update(obj);
	}
	
	@DeleteMapping("/api7/{Id}")// deleting resource or resources by id
	public String methodG(@PathVariable Integer Id) {
		return service.delete(Id);
	}
	
}