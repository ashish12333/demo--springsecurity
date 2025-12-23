package com.example.demospring.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demospring.security.model.Myuserdetail;
import com.example.demospring.security.model.Users;
import com.example.demospring.security.repo.UserRepo;

@Service
public class Myuserdetailservice implements UserDetailsService{

	
	@Autowired
	private UserRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		
		Users user =repo.findByUsername(username);
		
		if(user==null) {
			System.out.println("user not found");
		
		throw new UsernameNotFoundException("user not foud excp");
	}
		return new Myuserdetail(user);
		
	}
}
	
	


