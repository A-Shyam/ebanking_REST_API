package com.jspd.netbanking.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;


import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
@RedisHash(value = "TempUser", timeToLive = 30 )
public class TempUser {
	private String name;
	@Id
	private String email;
	private String mobile;
	private String dob;
	private String password;
	private String role;
	private int otp;
}
