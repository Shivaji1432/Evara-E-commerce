package com.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.Order;
import com.demo.model.User;
import com.demo.repo.OrderRepo;
import com.demo.service.OrderService;
@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	OrderRepo orderRepo;
	
	@Override
	public Order addorUpdateOrder(Order o) {
		
		return orderRepo.save(o);
	}
	@Override
	public List<Order> allOrders() {
	
		return orderRepo.findAll();
	}
	@Override
	public List<Order> orderByUser(User user) {
	
		return orderRepo.findByUser(user);
	}

}
