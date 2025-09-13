package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpController {
	
	@Autowired
	EmpService service;
   
	@PostMapping("/newEmp")
	public Emp NewEmp(@RequestBody Emp obj) {
		
	return service.addEmp(obj);	
	}
	
	@PostMapping("/newEmps")
	public List<Emp> NewEmps(@RequestBody List<Emp> obj) {
		
	return service.addEmps(obj);	
	}
	
	@GetMapping("/allEmps")
	public List<Emp> allEmps(){
		
		return service.showEmp();
	}
	
	@GetMapping("/allEmps2/{id}")
	public Emp allEmps2(@PathVariable int id){
		
		return service.findEmp( id);
	}
	
	
	@GetMapping("/getEmpName/{name}")
	public List<Emp> getEmpName(@PathVariable String name){
		return service.getEmpByName(name);
	}
	
	@DeleteMapping("/deleteEmp/{id}")
	public String deleteByID(@PathVariable int id) {
		return service.deleteEmp(id);
	}
	
	@PutMapping("/updateEmp")
	public Emp updateEmpBy(@RequestBody Emp obj) {
		return service.updateEmp(obj);
	}
	
}
