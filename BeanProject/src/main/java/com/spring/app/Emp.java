package com.spring.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope(value="prototype")
public class Emp {
	String name;
	int id;
	double salary;
	
	
	@Autowired//it inject means contains manager class in emp class
	@Qualifier("mngobj")
	Manager mng;
	
	
	
	public Manager getMng() {
		return mng;
	}
	public void setMng(Manager mng) {
		this.mng = mng;
	}
	
	public Emp() {
		super();
		System.out.println("object has been created");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public void display() {
		System.out.println("Emp function worked");
		mng.show();
	}
	
	
	
	

}
