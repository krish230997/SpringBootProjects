package com.spring.app;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {
	
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	
	@Autowired
	private UserRepository userRepo;
	
	
	@GetMapping("/test")
	@ResponseBody
	public String test() {
		User user=new User();
		user.setName("omkar palkar");
		user.setEmail("omkr2248@gmail.com");
		userRepo.save(user);
		return "Working";
		
		
	}
	
	@RequestMapping("/")
	public String home(Model model) {
		model.addAttribute("title","Home - Whatsapp");
		return "home";
	}
	
	@RequestMapping("/about")
	public String about(Model model) {
		model.addAttribute("title","About - Whatsapp");
		return "about";
	}
	
	
	@RequestMapping("/signup")
	public String signup(Model model) {
		model.addAttribute("title","Register - Whatsapp");
		model.addAttribute("user",new User());
		return "signup";
	}
//	
	//this handler for registering user
@PostMapping("/do_register")
	public String registerAdmin(@Valid @ModelAttribute("user") User user,HttpSession session,BindingResult result1,@RequestParam(value="agreement",defaultValue = "false") boolean agreement,Model model) {
		
	try {
		    
			
			if(!agreement) {
				System.out.println("You have not agreed the terms and conditions");
				throw new Exception("You have not agreed the terms and conditions");
			}
			
			
			if(result1.hasErrors()) {
				System.out.println("ERROR "+result1.toString());
				model.addAttribute("user",user);
				return "signup";
		}
			
			
			user.setRole("ROLE_USER");
			user.setGroup_name("JAVA");
			user.setPhone("7045472524");
			user.setPassword(passwordEncoder.encode(user.getPassword()));
			
			
			
			
			System.out.println("Agreement"+agreement);
			System.out.println("USER"+user);
			
			
			User result=this.userRepo.save(user);
			
			model.addAttribute("user",new User());
			
			session.setAttribute("message", new Message("Successfully Registered !!","alert-success"));
			
		
		return "signup";
		
		}catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("user",user);
			session.setAttribute("message",new Message("Something Went Wrong !!"+e.getMessage(), "alert-danger"));
            return "signup";
		    
		
		}
		
		
 }


     //handler for custom login
	
     @GetMapping("/signin")
     public String customLogin(Model model) {
	     
		model.addAttribute("title","Login Page");
		  return "login";
		
		
	}
     
 	//@PostMapping("check")//it is  for form submission 
 	//public String check( @Valid @ModelAttribute("admin") Admin admin,BindingResult result )//annotation,classname ,reference
 	/**{
 		if(result.hasErrors()) {
 		    return "login";
 		}
 		System.out.println(admin);
 		return "success";
      }**/
 	 






}

	
	



