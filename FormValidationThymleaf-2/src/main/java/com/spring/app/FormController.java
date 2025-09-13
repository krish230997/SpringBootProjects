package com.spring.app;

import javax.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;



@Controller
public class FormController {

	@GetMapping("home")//it load default page on browser.
	public String home(Model model)
	{
	  model.addAttribute("logindata",new LoginData());//reference,data
	  return "home";
	}
	
	@PostMapping("check")//it is  for form submission 
	public String check( @Valid @ModelAttribute("logindata") LoginData logindata,BindingResult result )//annotation,classname ,reference
	{
		if(result.hasErrors()) {
		    return "home";
		}
		System.out.println(logindata);
		return "success";
	}
	
	
	
	
	

}
