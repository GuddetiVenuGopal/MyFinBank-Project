package com.gl.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.project.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	

}
