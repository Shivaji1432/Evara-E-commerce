package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.OrderDetails;

public interface OrderDetailsRepo extends JpaRepository<OrderDetails, Integer>{

}
