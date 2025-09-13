package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
	@Autowired
	LaptopRepo repo;
	
	
public Laptop addLaptop(Laptop obj) {
		
		return repo.save(obj);
	}
	
	public List<Laptop> addLaptops(List<Laptop> obj){
		return repo.saveAll(obj);//for multiple objects
	}
	
	public List<Laptop> showLaptop(){
		return repo.findAll();//read operation
	}
	
	public Laptop findLaptop(int lid) {
		Laptop obj=repo.findById(lid).orElse(new Laptop());
		return obj;
		}

	public List<Laptop> getLaptopByLname(String lname){
		return repo.findByLname(lname);
	}
	
	public String deleteLaptop(int lid) {
		repo.deleteById(lid);//delete operation
		return "Delete Successfully!!";
	}
	
	public Laptop updateLaptop(Laptop obj) {
		
		Laptop exObj=repo.findById(obj.getLid()).orElse(new Laptop());//update operation
		exObj.setLname(obj.getLname());
		exObj.setLbrand(obj.getLbrand());
		exObj.setLprice(obj.getLprice());
		return repo.save(exObj);
		
		}
	
}	
