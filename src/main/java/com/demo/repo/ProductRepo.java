package com.demo.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Product;

public interface ProductRepo extends JpaRepository<Product, Integer>{

	List<Product> findByCategoryId(int id);

	 // All products with pagination
    Page<Product> findAll(Pageable pageable);

    // Products by category with pagination
    Page<Product> findByCategoryId(int cid, Pageable pageable);
}