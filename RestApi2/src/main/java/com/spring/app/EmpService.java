package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EmpService {
	
	@Autowired
	EmpRepo repo;
	
	public Emp addEmp(Emp obj) {
		
		return repo.save(obj);
	}
	
	public List<Emp> addEmps(List<Emp> obj){
		return repo.saveAll(obj);//for multiple objects
	}
	
	public List<Emp> showEmp(){
		return repo.findAll();//read operation
	}
	
	public Emp findEmp(int id) {
		Emp obj=repo.findById(id).orElse(new Emp());
		return obj;
		}

	public List<Emp> getEmpByName(String name){
		return repo.findByName(name);
	}
	
	public String deleteEmp(int id) {
		repo.deleteById(id);//delete operation
		return "Delete Successfully!!";
	}
	
	public Emp updateEmp(Emp obj) {
		
		Emp exObj=repo.findById(obj.getId()).orElse(new Emp());//update operation
		exObj.setName(obj.getName());
		exObj.setDept(obj.getDept());
		exObj.setEmail(obj.getEmail());
		exObj.setSalary(obj.getSalary());
		return repo.save(exObj);
		
		
	}
}
