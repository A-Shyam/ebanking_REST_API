package com.jspd.netbanking.service;

import java.security.SecureRandom;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jspd.netbanking.dto.UserDto;
import com.jspd.netbanking.entity.TempUser;
import com.jspd.netbanking.repository.TempUserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

	final TempUserRepo tempUserRepo;
	
	@Override
	public ResponseEntity<TempUser> register(UserDto userDto) {
		TempUser tempUser=new TempUser(userDto.getName(), userDto.getEmail(), 
				userDto.getMobile(), userDto.getDob(), 
				userDto.getPassword(), userDto.getRole(), new SecureRandom().nextInt(1000,10000));
		tempUserRepo.save(tempUser);
		return ResponseEntity.status(201).body(tempUser); 
	}

	@Override
	public ResponseEntity<TempUser> fetch(String email) {
		return ResponseEntity.status(200).body(tempUserRepo.findById(email).get());
	}

	
	
	
}
