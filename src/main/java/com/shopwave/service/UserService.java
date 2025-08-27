package com.shopwave.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.shopwave.Repostitory.UserRepo;
import com.shopwave.entity.User;

@Service
public class UserService {
	@Autowired
	private UserRepo userRepo;
	private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	public User createUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepo.save(user);
	}

}
