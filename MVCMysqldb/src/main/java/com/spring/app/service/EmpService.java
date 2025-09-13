package com.spring.app.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.app.model.Emp;
import com.spring.app.repo.EmpRepo;

@Service
public class EmpService {
	@Autowired
	EmpRepo repo;
	public void addEmp(Emp e) {
		repo.save(e);
	}
	
	public List<Emp> showEmp(){
		return repo.findAll();
	}
	
	public void delEmp(int id) {
		repo.deleteById(id);
		}
	
	public Emp editEmp(int id) {
		Emp obj=repo.findById(id).orElse(new Emp());
		return obj;
		}
	
	public List<Emp> searchEmpByName(String name){
		
		return repo.findByName(name);
	}
	
	


}
