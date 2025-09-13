package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
public class StudentController {
	@Autowired
	StudentService service;
	
	
	@RequestMapping("/home")
	public  String home(){
		return "home";
		}
	

	@PostMapping("saveStudent")
	public String saveEmp(Student obj,Model md) {
		service.addStudent(obj);
		md.addAttribute("msg","Record Added Successfully!");
		return "home";
		}
	
	
	
	@RequestMapping("details")
	public  String details(Model md){
		List<Student> obj=service.showStudent();
		md.addAttribute("obj",obj);
		return "details";
		}
	
	
	
	
	
	
	@GetMapping("delete/{id}")
	public String deleteStudent(@PathVariable int id) {
		service.delStudent(id);
		return "redirect:/details";
	}
	
	@GetMapping("edit/{id}")
	public String editStudent(@PathVariable int id,Model model) {
	   Student obj=service.editStudent(id);
	   model.addAttribute("obj",obj);
	   return "edit";
	
	
	}
	
	@PostMapping("/updateStudent")
	public String UpdateStudent(@ModelAttribute Student obj) {
		
		service.addStudent(obj);
		return "redirect:/details";
		
	}
	
	
	@PostMapping("findName")
	public String findName(String name,Model model) {
	 List<Student> obj=service.searchStudentByName(name);
	 model.addAttribute("obj",obj);
	 return "details";
		
	}
	
	

}
