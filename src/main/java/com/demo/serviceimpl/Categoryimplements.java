package com.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.Category;
import com.demo.repo.CategoryRepo;
import com.demo.service.CategoryService;
@Service
public class Categoryimplements implements CategoryService {

	@Autowired
	CategoryRepo categoryRepo;

	@Override
	public void addorUpdateCategory(Category c) {
		categoryRepo.save(c);
		
	}

	@Override
	public Category getCategoryById(int categoryId) {
		return categoryRepo.findById(categoryId).orElse(null);
	}
	
	 @Override
	    public List<Category> getAllCategories() {
	        return categoryRepo.findAll();
	    }

	 @Override
	 public void deleteById(int id) {
		 categoryRepo.deleteById(id);
	 }
}
