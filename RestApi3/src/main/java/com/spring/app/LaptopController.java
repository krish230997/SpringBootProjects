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
public class LaptopController {
	@Autowired
	LaptopService service;
	
	@PostMapping("/newLaptop")
	public Laptop NewLaptop(@RequestBody Laptop obj) {
		
	return service.addLaptop(obj);	
	}
	
	@PostMapping("/newLaptops")
	public List<Laptop> NewLaptops(@RequestBody List<Laptop> obj) {
		
	return service.addLaptops(obj);	//for multiple object
	}
	
	@GetMapping("/allLaptops")
	public List<Laptop> allLaptops(){
		
		return service.showLaptop();
	}
	
	@GetMapping("/allLaptops2/{lid}")
	public Laptop allLaptops2(@PathVariable int lid){
		
		return service.findLaptop( lid);
	}
	
	
	@GetMapping("/getLaptopName/{lname}")
	public List<Laptop> getLaptopName(@PathVariable String lname){
		return service.getLaptopByLname(lname);
	}
	
	@DeleteMapping("/deleteLaptop/{lid}")
	public String deleteByID(@PathVariable int lid) {
		return service.deleteLaptop(lid);
	}
	
	@PutMapping("/updateLaptop")
	public Laptop updateLaptopBy(@RequestBody Laptop obj) {
		return service.updateLaptop(obj);
	}

}
