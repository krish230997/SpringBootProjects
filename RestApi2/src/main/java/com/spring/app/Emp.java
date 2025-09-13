package com.spring.app;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="emp")//create operation
public class Emp {
	
	
	@Id
	@GeneratedValue
	private int id;
	
	private String name;
	private String email;
	private double salary;
	private String dept;

}
