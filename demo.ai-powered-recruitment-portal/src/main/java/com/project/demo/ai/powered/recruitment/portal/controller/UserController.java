package com.project.demo.ai.powered.recruitment.portal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.demo.ai.powered.recruitment.portal.dto.UserDto;
import com.project.demo.ai.powered.recruitment.portal.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
	 private final UserService userService;

	    @PostMapping
	    public ResponseEntity<UserDto> create(@RequestBody UserDto dto) {
	        return ResponseEntity.ok(userService.createUser(dto));
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<UserDto> get(@PathVariable Long id) {
	        return ResponseEntity.ok(userService.getUser(id));
	    }

	    @GetMapping
	    public ResponseEntity<List<UserDto>> list() {
	        return ResponseEntity.ok(userService.listUsers());
	    }
	    
	    // Register new user
	    @PostMapping("/register")
	    public ResponseEntity<UserDto> registerUser(@RequestBody UserDto dto) {
	        return ResponseEntity.ok(userService.createUser(dto));
	    }
}
