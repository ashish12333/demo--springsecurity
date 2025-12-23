package com.example.demospring.security.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demospring.security.model.Student;
import com.example.demospring.security.model.Users;

import jakarta.servlet.http.HttpServletRequest;


@RestController
public class StudentController {
	
	public List<Student> l1 = new ArrayList<>(List.of(
			new Student(1,"navin",60),
			new Student(2,"ashish",45)
			)) ;
	
	@GetMapping("/students")
	public List<Student> getstudent(){
		return  l1;
	}
	@GetMapping("/csrftoken")
	public CsrfToken getcsrftoken(HttpServletRequest request) {
		return  (CsrfToken) request.getAttribute("_csrf");
	}
	
	  @PostMapping("/students") 
	  public Student stud(@RequestBody Student student) {
	  l1.add(student); return student; }
	 
		
	

}