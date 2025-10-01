package com.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Order;
import com.demo.model.User;

public interface OrderRepo extends JpaRepository<Order, Integer>{

	public List<Order> findByUser(User user);
	
}
