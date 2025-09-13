package com.spring.app;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	@Autowired
	StudentRepo repo;
	
//	public Student addStudent(Student st) {
//		List<Laptop> lp=st.getLaptop();
//		
//		List<Laptop> laptop=new ArrayList<>();
//		 
//		
//		for(Laptop l:lp) {
//			
//		 laptop.add(l);	
//			
//		}
//		
//		st.setLaptop(laptop);
//		return repo.save(st);
//		
//	}
	
	
       public Student addStudent(Student st){
		
		return repo.save(st);
	}
	
	
	public List<Student> addStudents(List<Student> st){
		
		return repo.saveAll(st);
	}

}
