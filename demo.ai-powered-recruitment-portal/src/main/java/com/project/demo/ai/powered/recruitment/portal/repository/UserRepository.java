package com.project.demo.ai.powered.recruitment.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.demo.ai.powered.recruitment.portal.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long>{
	Optional<User> findByUsername(String username);
	
}
