package com.example.demospring.security.service;

import java.security.Key;

import java.security.NoSuchAlgorithmException;

//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
//import org.apache.tomcat.util.codec.binary.Base64;

import org.springframework.security.core.userdetails.UserDetails;

//import org.apache.commons.codec.binary.Base64;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import java.util.Base64;


@Service
public class JwtService {
	
	private String secretkey="";
	
	public JwtService() {
		try {
			KeyGenerator  keygen = KeyGenerator.getInstance("HmacSHA256");
			SecretKey sk=keygen.generateKey();
			secretkey=Base64.getEncoder().encodeToString(sk.getEncoded());
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

	public String generateToken(String username) {
		// TODO Auto-generated method stub
		
	
	
	
	Map<String,Object> m1 = new HashMap<>();
	
	return Jwts.builder()
			.claims()
			.add(m1)
			.subject(username)
			.issuedAt(new Date(System.currentTimeMillis()))
			.expiration(new Date(System.currentTimeMillis()+1000*60*30))
			.and()
			.signWith(getkey())
			.compact();
			
}
			private SecretKey getkey() {
				byte [] keybytes =Decoders.BASE64.decode(secretkey);	
				return Keys.hmacShaKeyFor(keybytes);
			}


			public String extractusername(String token) {
				// TODO Auto-generated method stub
				return extractClaim(token,Claims::getSubject);
			}


			


			private <T> T extractClaim(String token, Function<Claims,T> claimResolver) {
				// TODO Auto-generated method stub
				final Claims claims =extractAllClaims(token);
				return claimResolver.apply(claims);
				
				
			}


			private Claims extractAllClaims(String token) {
				// TODO Auto-generated method stub
				return Jwts.parser().verifyWith(getkey()).build().parseSignedClaims(token).getPayload();
			}


			public boolean validatetoken(String token, UserDetails userdetails) {
				// TODO Auto-generated method stub
				final String username=extractusername(token);
				return (username.equals(userdetails.getUsername()) && !isTokenExpired(token));
				
			}
			
			private boolean isTokenExpired (String token) {
				return extractExpiration(token).before(new Date());
				
			}
			
			private Date extractExpiration(String token) {
				return extractClaim(token,Claims::getExpiration);
			}
	
 
}
