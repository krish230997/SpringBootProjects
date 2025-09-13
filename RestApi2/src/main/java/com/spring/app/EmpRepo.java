package com.spring.app;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;



public interface EmpRepo extends JpaRepository<Emp,Integer> {
	List<Emp>findByName(String lname);//user defined method findByName

}
