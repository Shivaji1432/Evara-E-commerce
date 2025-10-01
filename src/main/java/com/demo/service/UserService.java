package com.demo.service;

import java.util.List;

import com.demo.model.User;

public interface UserService {

	void addOrUpdateUser(User u);
	
	List<User> getAllUser();
	
	User getUserById(int userId);
	
	User findByEmailAndPassword(String email,String pass);
}
