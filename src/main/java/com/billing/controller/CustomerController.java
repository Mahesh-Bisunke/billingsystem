package com.billing.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billing.entity.CustomerEntity;
import com.billing.service.CustomerService;

@RestController
@RequestMapping("/api")
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/create")
	public void createCustomer(@RequestBody CustomerEntity customerEntity) {
	
		customerService.addCustomer(customerEntity);
		
		
	}
	
	@GetMapping("read")
	public List<CustomerEntity> readCustomer() {
		
		
		return customerService.readAllCustomer();
		
		
	}
	
	
	@PutMapping("/update/{id}")
	public CustomerEntity updateCustomer(@PathVariable int id, @RequestBody CustomerEntity customerEntity) {
		return customerService.updateCutomer(id,customerEntity);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteCustomer(@PathVariable int id) {
		customerService.deleteCustomer(id);
		return "Customer with id  "+id +"  Deleted";
	}

}
