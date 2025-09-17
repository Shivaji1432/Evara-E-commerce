package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Cart;

public interface CartRepo extends JpaRepository<Cart, Integer>{

}
