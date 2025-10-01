package com.demo.service;

import java.util.List;

import com.demo.model.Order;
import com.demo.model.User;

public interface OrderService {  

	public Order addorUpdateOrder(Order o);
	public List<Order> allOrders();
	public List<Order> orderByUser(User user);
}