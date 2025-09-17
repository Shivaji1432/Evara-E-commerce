package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Order;

public interface OrderRepo extends JpaRepository<Order, Integer>{

}
