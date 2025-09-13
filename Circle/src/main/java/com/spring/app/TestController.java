package com.spring.app;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
//@ResponseBody
public class TestController {
	
	@RequestMapping("/omkar")
	public ModelAndView contact(Area_of_circle b){
		ModelAndView mv=new ModelAndView();
		mv.addObject("obj",b);
		mv.setViewName("NewFile");
		return mv;
	}	
}
