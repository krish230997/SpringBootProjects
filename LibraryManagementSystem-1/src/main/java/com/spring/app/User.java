package com.spring.app;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.GeneratedValue;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="user")//create operation
public class User {
	
	
	@Id
	@GeneratedValue
	private Integer Id;
	
	
	private String Name;
	private String Title;
	private String ISBN;
	private String Category;
	

}
