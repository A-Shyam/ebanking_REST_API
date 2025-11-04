package com.jspd.netbanking.repository;

import org.springframework.data.repository.CrudRepository;

import com.jspd.netbanking.entity.TempUser;

public interface TempUserRepo extends CrudRepository<TempUser, String>{

}
