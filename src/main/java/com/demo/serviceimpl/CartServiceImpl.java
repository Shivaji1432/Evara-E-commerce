package com.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.Cart;
import com.demo.model.User;
import com.demo.repo.CartRepo;
import com.demo.service.CartService;

@Service
public class CartServiceImpl implements CartService {

	@Autowired
	private CartRepo cartRepo;

	@Override
	public List<Cart> cartByUser(User user) {
		// call repository method
		return cartRepo.findByUser(user);
	}

	@Override
	public void addorUpdateCart(Cart c) {
		Cart existingCart = cartRepo.findByUserAndProduct(c.getUser(), c.getProduct());
		if (existingCart != null) {
			// update Qty
			existingCart.setQty(existingCart.getQty() + c.getQty());
			cartRepo.save(existingCart);
		} else {
			// new item
			cartRepo.save(c);
		}
	}

	@Override
	public Cart cartById(int id) {
		return cartRepo.findById(id).orElseThrow();
	}

	@Override
	public void delteCart(int id) {
		cartRepo.deleteById(id);
	}

	@Override
	public void updateCartQty(Cart c, int qty) {
		c.setQty(qty); // replace quantity
		cartRepo.save(c);

	}

}
