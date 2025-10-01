package com.demo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.model.OrderDetails;
import com.demo.repo.OrderDetailsRepo;
import com.demo.service.OrderDetailsService;
@Service
public class OrderDetailsServiceImpl implements OrderDetailsService {

	@Autowired
	OrderDetailsRepo detailsRepo;
	
	@Override
	public void addOrUpdate(OrderDetails details) {
		detailsRepo.save(details);
	}

}
