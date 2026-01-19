package com.demo.service;

import java.util.List;

import com.demo.model.User;
import com.demo.model.Wishlist;

public interface WishlistService {

	void addToWishlist(Wishlist wishlist);

	List<Wishlist> getUserWishlist(User user);

	void removeFromWishlist(int productId);

}
