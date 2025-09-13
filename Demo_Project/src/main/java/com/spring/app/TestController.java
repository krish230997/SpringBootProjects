package com.spring.app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;

@Controller
//@ResponseBody
public class TestController {
	@RequestMapping("/om")
	public String home(String name,HttpSession session){
		session.setAttribute("myname",name);
		return"web";//this is file name in src folder
		
	}
	
	@RequestMapping("/contact")
	public ModelAndView contact(String name){
		ModelAndView mv=new ModelAndView();
		mv.addObject("myname",name);
		mv.setViewName("web");
		return mv;
		
	}
	
	@RequestMapping("/about")
	public String about(){
		return"This about page";
		
	}
	
	@RequestMapping("/omkar")
	public ModelAndView contact(Emp employee){
		ModelAndView mv=new ModelAndView();
		mv.addObject("obj",employee);
		mv.setViewName("NewFile");
		return mv;
		
	}
	
	
	@RequestMapping("/prasad")
	public ModelAndView book(Book b){
		ModelAndView mv=new ModelAndView();
		mv.addObject("obj",b);
		mv.setViewName("NewFile2");
		return mv;
		
	}
	
	
	

}
