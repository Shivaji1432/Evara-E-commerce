package com.demo.service;

import java.util.List;
import com.demo.model.Product;

public interface ProductService{

	void addOrUpdateProduct(Product p);

	List<Product> getAllProducts();
	
	Product getProductById(int productsId);
	
	void deleteProduct(int id);
	
	List<Product> getProductByCategoryId(int id);
}
