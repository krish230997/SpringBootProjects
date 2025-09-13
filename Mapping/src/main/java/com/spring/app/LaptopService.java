package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
	
	@Autowired
	LaptopRepo repo;
	
	
	public Laptop addLaptop(Laptop lp) {
		
		return repo.save(lp);
	}
	
	public List<Laptop> addLaptops(List<Laptop> lp) {
		
		return repo.saveAll(lp);
	}

}
