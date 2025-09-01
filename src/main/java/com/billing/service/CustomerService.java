package com.billing.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.billing.entity.CustomerEntity;
import com.billing.repository.CustomerRepository;


@Service
public class CustomerService {

	@Autowired
	
	private CustomerRepository customerRepository;
	
	public void addCustomer(CustomerEntity customerEntity) {
	customerRepository.save(customerEntity);
		
	}

	

	public List<CustomerEntity> readAllCustomer() {
		
		return customerRepository.findAll();
	}



	public CustomerEntity updateCutomer(int id, CustomerEntity customerEntity) {
		
		 CustomerEntity customer = customerRepository.findById(id).orElse(null);
	        if (customer != null) {
	            customer.setName(customerEntity.getName());
	            customer.setAddress(customerEntity.getEmail());
	            customer.setAddress(customerEntity.getAddress());
	            return customerRepository.save(customer);
	        }
	        return null;
		
		
	}



	public void deleteCustomer(int id) {
	
		customerRepository.deleteById(id);
		
	}

}
