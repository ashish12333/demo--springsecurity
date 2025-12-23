package com.example.demospring.security.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demospring.security.service.JwtService;
import com.example.demospring.security.service.Myuserdetailservice;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@Component
public class JwtFilter extends OncePerRequestFilter{
@Autowired
JwtService service;

@Autowired
ApplicationContext context;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		// Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ0YW55YSIsImlhdCI6MTc2NjE1Njg2NiwiZXhwIjoxNzY2MTU2OTc0fQ.3W-0QdchSIz0n5kXYDnfcIAoVxlPyn-AOO_UwQFlZ9A
		
		String authheader =request.getHeader("Authorization");
		String token=null;
		String username=null;
			
			if(authheader!=null && authheader.startsWith("Bearer")) {
				token=authheader.substring(7);
			username=service.extractusername(token);
			}
			if(username!= null &&SecurityContextHolder.getContext().getAuthentication()==null) {
				
				UserDetails userdetails = context.getBean(Myuserdetailservice.class).loadUserByUsername(username);
				
				if(service.validatetoken(token,userdetails ));
				
			UsernamePasswordAuthenticationToken authtoken = new UsernamePasswordAuthenticationToken(userdetails,null,userdetails.getAuthorities());
			authtoken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			SecurityContextHolder.getContext().setAuthentication(authtoken);
			
		}
		filterChain.doFilter(request,response);
	}

}
