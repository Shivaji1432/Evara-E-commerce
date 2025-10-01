package com.demo.service;

import java.util.List;

import com.demo.model.Cart;
import com.demo.model.User;

public interface CartService {
	
	public void addorUpdateCart(Cart c);
	public void updateCartQty(Cart c, int qty);
	public List<Cart> cartByUser(User user);
	public Cart cartById(int id);
	public void delteCart(int id);
	
}
