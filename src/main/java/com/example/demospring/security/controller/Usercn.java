package com.example.demospring.security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demospring.security.model.Users;
import com.example.demospring.security.service.Userclass;

@RestController
public class Usercn {
	
@Autowired
private Userclass cl;




     @PostMapping("/register")
	public Users register(@RequestBody Users user) {
		
		return cl.register(user);
		
	}
     
     
     @PostMapping("/login")
     public String login(@RequestBody Users user) {
    	 
		return cl.verify(user);
    	 
     }
	
}
