package com.spring.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class StudentService {
	@Autowired
	StudentRepo repo;
	public void addStudent(Student s) {
		repo.save(s);
	}
	
	public List<Student> showStudent(){
		return repo.findAll();
	}
	
	public void delStudent(int id) {
		repo.deleteById(id);
		}
	
	public Student editStudent(int id) {
		Student obj=repo.findById(id).orElse(new Student());
		return obj;
		}
	
	public List<Student> searchStudentByName(String name){
		
		return repo.findByName(name);
	}

}
