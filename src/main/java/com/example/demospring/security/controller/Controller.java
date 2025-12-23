package com.example.demospring.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class Controller {
	
	
	@GetMapping("/")
	public String greet(HttpServletRequest request) {
		return "welcome to ashish greet <br>" + request.getSession().getId();
	}

}
