package com.demo.service;

import java.util.List;

import com.demo.model.Category;

public interface CategoryService {
	
	public void addorUpdateCategory(Category c);

	public Category getCategoryById(int categoryId);

	public List<Category> getAllCategories();
	
	public void deleteById(int id);
}
