package com.practice.demo.utility;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.practice.demo.entity.UserEntity;
import com.practice.demo.repo.UserRepo;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

	private UserRepo repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		UserEntity user = repo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found" + username));

		UserDetails userDetails = User.withUsername(user.getUsername()).password(user.getPassword())
				.roles(user.getRole().replace("ROLE_", "")).build();

		return userDetails;
	}

}
