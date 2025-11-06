package com.practice.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.demo.entity.UserEntity;
import com.practice.demo.repo.UserRepo;
import com.practice.demo.utility.JwtUtil;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {

	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;
	private final UserRepo repo;
	private final PasswordEncoder passwordEncoder;

	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody UserEntity user) {

		if (repo.findByUsername(user.getUsername()).isPresent()) {
			return ResponseEntity.badRequest().body("username already exists");
		}

		user.setPassword(passwordEncoder.encode(user.getPassword()));
		if (user.getRole() == null) {
			user.setRole("ROLE_USER");
		}
		repo.save(user);
		return ResponseEntity.ok("user registered successfully");

	}

	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody UserEntity user) {

		authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		String token = jwtUtil.generateToken(user.getUsername());
		return ResponseEntity.ok(token);

	}
}
