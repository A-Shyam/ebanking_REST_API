package com.jspd.netbanking.service;

import org.springframework.http.ResponseEntity;

import com.jspd.netbanking.dto.UserDto;
import com.jspd.netbanking.entity.TempUser;

public interface UserService {
	
	ResponseEntity<TempUser> register(UserDto userDto);
	ResponseEntity<TempUser> fetch(String email);
}
