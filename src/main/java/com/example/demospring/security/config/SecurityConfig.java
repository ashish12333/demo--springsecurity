package com.example.demospring.security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
    private UserDetailsService service;
	
	@Autowired
	private JwtFilter jwtfilter;
	
	
   @Bean
	public SecurityFilterChain securityfilterchain (HttpSecurity http) throws Exception {
     http.csrf(customizer->customizer.disable());
     http.authorizeHttpRequests(request->request.requestMatchers("register","login").permitAll().anyRequest().authenticated());
 	 //  http.formLogin(Customizer.withDefaults());
	   http.httpBasic(Customizer.withDefaults());
	   http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	    .addFilterBefore(jwtfilter, UsernamePasswordAuthenticationFilter.class);
	   
		return http.build();
	}
//   
//   @Bean
//   public UserDetailsService userdetailservice() {
//	   
//	   UserDetails user1 =User
//			   
//			   .withDefaultPasswordEncoder()
//			   .username("Ashish")
//	           .password("ashish@123")
//	           .roles("A")
//	           .build();
//	           
//	           
//	    UserDetails user2=User
//	    		.withDefaultPasswordEncoder()
//			   .username("harsh")
//	           .password("h@123")
//	           .roles("A")
//	           .build();
//	           
//	   return new InMemoryUserDetailsManager(user1,user2);
//   
   @Bean
   public AuthenticationProvider authentication() {
	   DaoAuthenticationProvider provd = new DaoAuthenticationProvider();
	   provd.setPasswordEncoder(new BCryptPasswordEncoder(12));
	   provd.setUserDetailsService(service);
			   
			   return provd;
	   
	   
   }
   
   
   @Bean
   public AuthenticationManager authenticationmanager(AuthenticationConfiguration config) throws Exception {
	return config.getAuthenticationManager();
	   
   }
	
	
	
		
	

}
	