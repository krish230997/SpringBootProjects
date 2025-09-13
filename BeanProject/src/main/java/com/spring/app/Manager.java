package com.spring.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("mngobj")
public class Manager {
	String mname;
	int mid;
	double msalary;
	
	
	public String getMname() {
		return mname;
	}
	public void setMname(String mname) {
		this.mname = mname;
	}
	public int getMid() {
		return mid;
	}
	public void setMid(int mid) {
		this.mid = mid;
	}
	public double getMsalary() {
		return msalary;
	}
	public void setMsalary(double msalary) {
		this.msalary = msalary;
	}
	 public void show(){
		 System.out.println("Manager Function Worked");
	 }
	

}
