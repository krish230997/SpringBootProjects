package com.spring.app;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepo extends JpaRepository<Laptop,Integer> {
	List<Laptop>findByLname(String lname);//user defined method findByName

}
