package com.bway.springtest.service;

import com.bway.springtest.model.User;

public interface UserService {
	
	void userSingup(User user);
	
	User userLogin(String un, String psw);
}
