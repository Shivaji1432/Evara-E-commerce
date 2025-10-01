package com.demo.repo;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;

import com.demo.model.Cart;
import com.demo.model.Product;
import com.demo.model.User;

public interface CartRepo extends JpaRepository<Cart, Integer> {

	List<Cart> findByUser(User user);

	Cart findByUserAndProduct(User user, Product product);
	
//	@Query("SELECT c FROM Cart c JOIN FETCH c.product p JOIN FETCH p.category WHERE c.user = :user")
//	List<Cart> findByUserWithProductAndCategory(@Param("user") User user);
}
