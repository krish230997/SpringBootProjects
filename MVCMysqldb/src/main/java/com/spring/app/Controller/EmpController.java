package com.spring.app.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.spring.app.model.Emp;
import com.spring.app.service.EmpService;

@Controller
public class EmpController {
	
	@Autowired
	EmpService service;
	
	
	@RequestMapping("/home")
	public  String home(){
		return "home";
		}
		
	
	@RequestMapping("details")
	public  String details(Model md){
		List<Emp> obj=service.showEmp();
		md.addAttribute("obj",obj);
		return "details";
		}
	
	
	@PostMapping("saveEmp")
	public String saveEmp(Emp obj,Model md) {
		service.addEmp(obj);
		md.addAttribute("msg","Record Added Successfully!");
		return "home";
		}
	
	
	
	@GetMapping("delete/{id}")
	public String deleteEmp(@PathVariable int id) {
		service.delEmp(id);
		return "redirect:/details";
	}
	
	@GetMapping("edit/{id}")
	public String editEmployee(@PathVariable int id,Model model) {
	   Emp obj=service.editEmp(id);
	   model.addAttribute("obj",obj);
	   return "edit";
	
	
	}
	
	@PostMapping("/updateEmp")
	public String UpdateEmp(@ModelAttribute Emp obj) {
		
		service.addEmp(obj);
		return "redirect:/details";
		
	}
	
	
	@PostMapping("findName")
	public String findName(String name,Model model) {
	 List<Emp> obj=service.searchEmpByName(name);
	 model.addAttribute("obj",obj);
	 return "details";
		
	}
	}
	
	
	
	
	
	


