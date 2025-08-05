package com.bway.springtest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bway.springtest.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	
	User findByUsernameAndPassword(String un, String psw);
	
}
