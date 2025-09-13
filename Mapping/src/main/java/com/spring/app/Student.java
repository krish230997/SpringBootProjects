package com.spring.app;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="db_student")
public class Student {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sid;
	private String sname;
	private String scourse;
	
	
	@ManyToMany(mappedBy="student",cascade = CascadeType.ALL)//cascade=reflect changes
//	@JoinColumn(name="lid")
	
	private List<Laptop> laptop;


	public int getSid() {
		return sid;
	}


	public void setSid(int sid) {
		this.sid = sid;
	}


	public String getSname() {
		return sname;
	}


	public void setSname(String sname) {
		this.sname = sname;
	}


	public String getScourse() {
		return scourse;
	}


	public void setScourse(String scourse) {
		this.scourse = scourse;
	}


	public List<Laptop> getLaptop() {
		return laptop;
	}


	public void setLaptop(List<Laptop> laptop) {
		this.laptop = laptop;
	}


	
	
	

}
