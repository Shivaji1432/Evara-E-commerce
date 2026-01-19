package com.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.demo.model.Product;
import com.demo.repo.ProductRepo;
import com.demo.service.ProductService;
@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductRepo productRepo;
	
	@Override
	public void addOrUpdateProduct(Product p) {
		productRepo.save(p);
	}

	@Override
	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}

	@Override
	public Product getProductById(int productsId) {
		
		return productRepo.findById(productsId).orElseThrow();
	}

	@Override
	public void deleteProduct(int id) {
		productRepo.deleteById(id);
		
	}

	@Override
	public List<Product> getProductByCategoryId(int id) {
		return productRepo.findByCategoryId(id);
	}

	@Override
	public Page<Product> getAllProductsPaginated(int page, int size) {
		  return productRepo.findAll(PageRequest.of(page - 1, size));
    }

	@Override
	public Page<Product> getProductsByCategoryPaginated(int cid, int page, int size) {
		  return productRepo.findByCategoryId(cid, PageRequest.of(page - 1, size));
    }
	


}
