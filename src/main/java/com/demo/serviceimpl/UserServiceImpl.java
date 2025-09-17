package com.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.User;
import com.demo.repo.UserRepo;
import com.demo.service.UserService;
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepo repo;
	
	@Override
	public void addOrUpdateUser(User u) {
		repo.save(u);
	}

	@Override
	public List<User> getAllUser() {
		
		return repo.findAll();
	}

	@Override
	public User getUserById(int userId) {
		// TODO Auto-generated method stub
		return repo.findById(userId).orElseThrow();
	}

	
	@Override
	public User login(String email, String pass) {
		// TODO Auto-generated method stub
		return repo.findByEmailAndPassword(email, pass);
	}

}
