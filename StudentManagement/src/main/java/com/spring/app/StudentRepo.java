package com.spring.app;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;



public interface StudentRepo extends JpaRepository<Student,Integer>{
	List<Student>findByName(String name);//user defined method findByName

}
