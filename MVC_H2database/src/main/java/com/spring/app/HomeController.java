package com.spring.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.spring.app.dao.Laptop;
import com.spring.app.repository.LaptopRepo;


@Controller
public class HomeController {
	@Autowired
	LaptopRepo repo;
	
	
	@GetMapping("home")
	public String home() {
		return "home";
		
	}
	
	
	@PostMapping("addLaptop")
	public String addLaptop(Laptop lp) {
		repo.save(lp);
		return "home";
	}
	
	@GetMapping("getdata")
	public String Check() {
		return "getdata";
	}
	
	@GetMapping("getLaptop")
	public ModelAndView getLaptop(@RequestParam int lid) {
		ModelAndView mv=new ModelAndView();
		Laptop mylap=repo.findById(lid).orElse(new Laptop());
		mv.addObject("lap",mylap);
		mv.setViewName("show");
		return mv;
		
	}
	
	
}
