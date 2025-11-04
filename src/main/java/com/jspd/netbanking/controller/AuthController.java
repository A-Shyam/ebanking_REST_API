package com.jspd.netbanking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jspd.netbanking.dto.UserDto;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	@PostMapping("/register")
	public ResponseEntity<UserDto> saveUser(@RequestBody UserDto userDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
	}
}
