package com.spring.app.repository;

import org.springframework.data.repository.CrudRepository;

import com.spring.app.dao.Laptop;

public interface LaptopRepo extends CrudRepository<Laptop,Integer> {
	

}
