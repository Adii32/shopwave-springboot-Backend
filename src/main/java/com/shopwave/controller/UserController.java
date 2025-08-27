package com.shopwave.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopwave.Utils.JwtUtil;
import com.shopwave.entity.User;
import com.shopwave.service.UserDetailsServiceImpl;
import com.shopwave.service.UserService;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins="http://localhost:4200")
public class UserController {
	@Autowired
	private JwtUtil jwtUtil;
	@Autowired
	private UserDetailsServiceImpl userDetailsService;
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private UserService userService;
	@PostMapping("/sign-up")
	public ResponseEntity<User> createUser(@RequestBody User user){
		
		try {
		User user2 = this.userService.createUser(user);
		return ResponseEntity.ok(user);
		} catch (Exception e) {
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}
	}
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody User user){
		
		try {
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getName(), user.getPassword()));
		UserDetails userDetails = userDetailsService.loadUserByUsername(user.getName());
		String jwt = jwtUtil.generateToken(userDetails);
		
		return new ResponseEntity<>(jwt,HttpStatus.OK);
		} catch (Exception e) {
			 e.printStackTrace(); 
		return new ResponseEntity<>("username password incorrect",HttpStatus.UNAUTHORIZED);
		}
	}
	

}
