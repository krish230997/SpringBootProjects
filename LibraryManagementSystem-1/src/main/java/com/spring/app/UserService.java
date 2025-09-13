package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	
	@Autowired
	UserRepo repo;
	
	public User createA(User obj) { // creating single resource.resource means object
		
		return repo.save(obj);
	}
	
	public List<User> createB(List<User> obj){// creating list of resources (multiple objects) 
		return repo.saveAll(obj);//for multiple objects
	}
	

	public User readA(Integer Id) {//retrieving / reading resource or resources by id
		//User obj=repo.findById(id).orElse(new User());
		//return obj;
		
		return repo.findById(Id).orElse(new User());
		
		}

	public List<User> readB(String Name){//retrieving / reading resource  or resources by name.it is optional
		return repo.findByName(Name);
	}
	
	
	public List<User> readC(){//retrieving / reading list of resources
		return repo.findAll();
	}
	
	

	public User update(User obj) {//updating resource
		
		User exObj=repo.findById(obj.getId()).orElse(new User());//update operation
		exObj.setName(obj.getName());
		exObj.setTitle(obj.getTitle());
		exObj.setISBN(obj.getISBN());
		exObj.setCategory(obj.getTitle());
		return repo.save(exObj);
		
		
	}
	
	
	public String delete(Integer Id) {// deleting resource or resources by id
		//delete operation
		 repo.deleteById(Id);
		return "DELETED SUCCESSFULLY";
	}
	
}

