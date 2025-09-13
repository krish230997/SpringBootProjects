package com.spring.app;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
	List<User>findByName(String Name);//user defined method findByName
}