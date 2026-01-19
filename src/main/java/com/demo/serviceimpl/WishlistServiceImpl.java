package com.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.User;
import com.demo.model.Wishlist;
import com.demo.repo.WishlistRepo;
import com.demo.service.WishlistService;
@Service
public class WishlistServiceImpl implements WishlistService {

	@Autowired
	WishlistRepo repo;

	@Override
	public void addToWishlist(Wishlist wishlist) {
		repo.save(wishlist);
		
	}

	@Override
	public List<Wishlist> getUserWishlist(User user) {
		return repo.findByUser(user);
	}

	  @Override
	    public void removeFromWishlist(int pid) {
	        // Only delete the specific wishlist entry by ID
	        if(repo.existsById(pid)) {
	            repo.deleteById(pid);
	        }
	    }
	
	

}
