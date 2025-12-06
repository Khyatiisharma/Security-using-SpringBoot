package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AuthRequest;
import com.example.demo.utility.JwtUtil;

@RestController
public class AuthControllerr {
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	AuthenticationManager authenticationManger;
    
	@PostMapping("/au")
	public String generateTokenandsend(@RequestBody AuthRequest authRequest) {
		
		try {
			authenticationManger.authenticate(
					new UsernamePasswordAuthenticationToken(authRequest.getUsername(),authRequest.getPassword())
					);
			return  jwtUtil.generateToken(authRequest.getUsername());
		} catch(Exception e) {
			throw e;
		}
		
		
	}
	
}
