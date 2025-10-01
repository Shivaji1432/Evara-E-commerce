package com.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{

	List<Product> findByCategoryId(int id);
}
