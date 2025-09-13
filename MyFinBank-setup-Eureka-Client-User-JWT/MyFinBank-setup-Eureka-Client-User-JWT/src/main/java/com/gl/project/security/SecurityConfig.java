 package com.gl.project.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	 @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http.csrf(csrf -> csrf.disable())
	            .authorizeHttpRequests(auth -> auth
	            	.requestMatchers("/auth/register", "/auth/login").permitAll() //register and login permit all the users
	                .requestMatchers("/auth/admin/**").hasRole("ADMIN")
	                .requestMatchers("/auth/customer/**").hasRole("CUSTOMER")
	                .requestMatchers("/auth/users").hasRole("ADMIN") // admin can manage the users
	                .requestMatchers("/auth/deposits/**").hasAnyRole("ADMIN", "CUSTOMER") //Both admin and customer can manage the deposits
	                .requestMatchers("/auth/transactions/**").hasAnyRole("ADMIN", "CUSTOMER") //Both admin and cutomer can manage the transactions
	                .anyRequest().authenticated()
	            );
	        return http.build();
	    }
	 
	 @Bean
	    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }
	 
	 @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

}
