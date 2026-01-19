package com.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.User;
import com.demo.model.Wishlist;

public interface WishlistRepo extends JpaRepository<Wishlist, Integer> {

	List<Wishlist> findByUser(User user);

}
