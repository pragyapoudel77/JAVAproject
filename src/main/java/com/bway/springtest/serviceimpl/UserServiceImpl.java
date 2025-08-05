package com.bway.springtest.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bway.springtest.model.User;
import com.bway.springtest.repository.UserRepository;
import com.bway.springtest.service.UserService;
@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepo;	
	
	@Override
	public void userSingup(User user) {
		
		userRepo.save(user);
	}

	@Override
	public User userLogin(String un, String psw) {
		
		
		return userRepo.findByUsernameAndPassword(un, psw);
	}

}
