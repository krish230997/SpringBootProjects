package com.spring.app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class TestController {
	
	@RequestMapping("home")
	public String home(){
		int a=34,b=12,c=23;
		return "Addition is "+(a+b+c);
		
	}
	
	@RequestMapping("detail")
	public ModelAndView detail(){
		
		ModelAndView mv = new ModelAndView();
		mv.setViewName("NewFile.jsp");
		return mv;
		
	}


}
