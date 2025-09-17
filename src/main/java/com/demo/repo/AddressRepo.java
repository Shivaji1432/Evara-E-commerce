package com.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Address;

public interface AddressRepo extends JpaRepository<Address, Integer> {

}
