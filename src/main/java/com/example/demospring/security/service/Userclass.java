package com.example.demospring.security.service;

//import org.apache.tomcat.util.net.openssl.ciphers.Authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demospring.security.model.Users;
import com.example.demospring.security.repo.UserRepo;




@Service
public class Userclass {
	
	@Autowired 
	private UserRepo repo;
	
	
	@Autowired
	JwtService service;
	
	@Autowired
	AuthenticationManager authmanager;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder ();
	
	public Users register(Users user) {
		
		user.setPassword(encoder.encode(user.getPassword()));
		
		return repo.save(user);
		
	}

	public String verify(Users user) {
		
		Authentication auth =authmanager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
		// TODO Auto-generated method stub
		if(auth.isAuthenticated())
			return service.generateToken(user.getUsername());
			
			
			return "fail";
		}
	}


