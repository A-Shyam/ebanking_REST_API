package com.jspd.netbanking.service;

import org.springframework.http.ResponseEntity;

import com.jspd.netbanking.dto.ResponseDto;
import com.jspd.netbanking.dto.UserDto;


public interface UserService {
	
	ResponseEntity<ResponseDto> register(UserDto dto);
	
	String check(String email);

	
}
