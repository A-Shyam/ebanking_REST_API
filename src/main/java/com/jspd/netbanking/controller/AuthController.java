package com.jspd.netbanking.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspd.netbanking.dto.UserDto;
import com.jspd.netbanking.entity.TempUser;
import com.jspd.netbanking.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

	private final UserService userService;

	@PostMapping("/register")
	public ResponseEntity<TempUser> saveUser(@RequestBody @Valid UserDto userDto) {
		return userService.register(userDto);
	}
	
	@GetMapping("/verify/{email}")
	public ResponseEntity<TempUser> fetch(@PathVariable String email) {
		return userService.fetch(email);
	}
}
