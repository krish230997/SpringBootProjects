package com.spring.app;

import java.io.File;
//import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.Principal;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpSession;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;








@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ContactRepository contactRepository;
	
	//method for adding common data to response
	@ModelAttribute
	public void addCommonData(Model model,Principal principal) {
		String userName=principal.getName();
		System.out.println("USERNAME="+userName);
		
		//get the user using username(Email)
		
		
		User user=userRepository.getUserByUserName(userName);
		System.out.println("USER="+user);
		
		
		model.addAttribute("user", user);
		
	}
	
	
	
	//dashboard home
	@RequestMapping("/index")
	public String dashboard(Model model,Principal principal) {
		
		model.addAttribute("title","User Dashboard");
		return "normal/user_dashboard";
	}

     
	
	
	//open add form handler
	@GetMapping("/add-contact")
	public String openAddContactForm(Model model) {
		model.addAttribute("title","Add Contact");
		model.addAttribute("contact",new Contact());
		return "normal/add_contact_form";
	}
	

	
	
	
/**	
	// processing add contact form
	@PostMapping("/process-contact")
	public String processContact(@ModelAttribute Contact contact,@RequestParam("profileImage") MultipartFile file, Principal principal,HttpSession session) {
		
		
		try {
		String name=principal.getName();
	User user=this.userRepository.getUserByUserName(name);
		
		//processing and uploading file..
		if(file.isEmpty()) {
		
			System.out.println("File is empty");
			
		}
		
		else {
			
			contact.setImage(file.getOriginalFilename());
			File saveFile=new ClassPathResource("static/img").getFile();
			
			Path path=Paths.get(saveFile.getAbsolutePath()+File.separator+file.getOriginalFilename());
			
			Files.copy(file.getInputStream(),path,StandardCopyOption.REPLACE_EXISTING);
			
			System.out.println("Image is uploaded");
			
		}
		
		
		
		
		user.getContacts().add(contact);
		contact.setUser(user);
		
		
		this.userRepository.save(user);
		
		System.out.println("DATA"+contact);
		
		System.out.println("Added to data base");
	
	     //message success.......
		 session.setAttribute("message",new Message("Your contact is added  !! Add more..","success"));
	
		
		}catch(Exception e) {
		
		System.out.println("ERROR "+e.getMessage());
			e.printStackTrace();
			//message error
	        session.setAttribute("message",new Message("Some went wrong !! Try again..","danger"));
			
		}
		return "normal/add_contact_form";
}**/
	
	
	
	
	

	
	// processing add contact form
	@PostMapping("/process-contact")
	public String processContact(@ModelAttribute Contact contact,Principal principal,HttpSession session) {
		
		
		
		
		try {
		String name=principal.getName();
		User user=this.userRepository.getUserByUserName(name);
		
		 
		
		user.getContacts().add(contact);
		contact.setUser(user);
		
		
		this.userRepository.save(user);
		
		System.out.println("DATA"+contact);
		
		System.out.println("Added to data base");
		
		//message success.......
		session.setAttribute("message",new Message("Your contact is added  !! Add more..","success"));
		
		}catch(Exception e) {
			
		System.out.println("ERROR"+e.getMessage());
			e.printStackTrace();
			//message error
            session.setAttribute("message",new Message("Some went wrong !! Try again..","danger"));
			
			
		}
		
		
		return "normal/add_contact_form";
		
	} 
	
	
	
	
	
	
	
	
	//show contacts handler
	//per page = 5[n]
	//current page = 0 [page]
	
	@GetMapping("/show-contacts/{page}")
	public String showContacts(@PathVariable("page") Integer page,Model m,Principal principal) {
		m.addAttribute("title","Show User Contacts");
		//contact ki list ko bhejani hai
		
		String userName = principal.getName();
		User user = this.userRepository.getUserByUserName(userName);
		
		
		//currentPage-page
		//Contact Per page - 5
		Pageable pageable=PageRequest.of(page, 3);
		
		Page<Contact> contacts = this.contactRepository.findContactsByUser(user.getUid(),pageable);
		m.addAttribute("contacts",contacts);
		m.addAttribute("currentPage",page);
		m.addAttribute("totalPages",contacts.getTotalPages());
		
		
		return "normal/show_contacts";
		
	}
	
	
	//Whatsup Chat-one to one chat
	 @GetMapping("/chat")
	    public String home() {
	    	
	    	return "normal/index";
	    	
	    }
	 
	 //showing particular contact details.
	 
	 @RequestMapping("/{cId}/contact")
	 public String showContactDetail(@PathVariable("cId") Integer cId,Model model,Principal principal)
	 {
		
		 System.out.println("CID"+cId);
		 
		 Optional<Contact> contactOptional=this.contactRepository.findById(cId);
		 Contact contact=contactOptional.get();
		 
		 
		 //
		 String userName = principal.getName();
		 User user = this.userRepository.getUserByUserName(userName);
		 
		 
		 if(user.getUid()==contact.getUser().getUid()) 
		 {
		     model.addAttribute("contact",contact); 
			 model.addAttribute("title",contact.getName());
		 }
		
		 
		 
		 return "normal/contact_detail"; 
	 }
	 
	 
	 //delete contact handler
	 @GetMapping("/delete/{cid}")
	 public String deleteContact(@PathVariable("cid") Integer cId,Model model,HttpSession session,Principal principal) 
	 {	 
	 
	   
		 
		System.out.println("CID"+cId);
		 
		 
		Contact contact = this.contactRepository.findById(cId).get();
	   
	    //check...Assignment..
	   // System.out.println("Contact"+contact.getcId());
	   //contact.setUser(null);
	    
	    
	    //this.contactRepository.delete(contact);
	    
	    User user = this.userRepository.getUserByUserName(principal.getName());
	    user.getContacts().remove(contact);
	    this.userRepository.save(user);
		
		
		
		
		System.out.println("DELETED");
	    session.setAttribute("message", new Message("Contact deleted successfully...","success"));
		 
		 return "redirect:/user/show-contacts/0";
		 
	 }
	 
	 
	// your profile handler
	 @GetMapping("/profile")
	 public String yourProfile(Model model)
	{
		model.addAttribute("title","Profile Page");
		 
		 return "normal/profile";
	}
	 
	 
	 
}
