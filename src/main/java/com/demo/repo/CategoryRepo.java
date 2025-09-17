package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Category;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

}
