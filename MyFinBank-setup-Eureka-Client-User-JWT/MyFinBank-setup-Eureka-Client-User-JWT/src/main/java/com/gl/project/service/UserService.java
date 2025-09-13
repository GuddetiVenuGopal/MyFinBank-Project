package com.gl.project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gl.project.model.User;
import com.gl.project.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.passwordEncoder =passwordEncoder;
	}
	
	// Register user and save the user
	public User register(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword() ) );
		return userRepository.save(user);
	}
	
	// Finding the user wether the user existing or not by using username 
	 public User findByUsername(String username) {
	        return userRepository.findByUsername(username).orElse(null);
	    }

}
