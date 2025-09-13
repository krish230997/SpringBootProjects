package com.spring.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.app.model.Emp;

@Repository
public interface EmpRepo extends JpaRepository<Emp,Integer>{
	List<Emp>findByName(String name);//user defined method findByName

}
