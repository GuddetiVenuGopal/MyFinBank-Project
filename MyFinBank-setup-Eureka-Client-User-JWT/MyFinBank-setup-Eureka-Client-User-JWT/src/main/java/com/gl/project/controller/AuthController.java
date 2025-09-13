package com.gl.project.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gl.project.model.User;
import com.gl.project.security.JwtUtil;
import com.gl.project.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	@Autowired
    private UserService userService;
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
    private JwtUtil jwtUtil;
	
	    @PostMapping("/register")
	    public User registerUser(@RequestBody User user) {
	        return userService.register(user);
	    }

	    @PostMapping("/login")
	    public Map<String, String> login(@RequestBody User loginRequest) {
	        User user = userService.findByUsername(loginRequest.getUsername());
	        if (user != null && encoder.matches(loginRequest.getPassword(), user.getPassword())) {
	            String token = jwtUtil.generateToken(user.getUsername());
	            Map<String, String> response = new HashMap<>();
	            response.put("token", token);
	            return response;
	        }
	        throw new RuntimeException("Invalid username or password");
	    }
	 
	 @PostMapping("/logout")
	    public Map<String, String> logout() {
	        Map<String, String> response = new HashMap<>();
	        response.put("message", "Logout successful (delete token on client side)");
	        return response;
	    }


}
