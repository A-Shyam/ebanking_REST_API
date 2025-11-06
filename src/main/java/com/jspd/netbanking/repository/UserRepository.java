package com.jspd.netbanking.repository;

public interface UserRepository {

	boolean existsByEmailOrMobile(String email, String mobile);

}
