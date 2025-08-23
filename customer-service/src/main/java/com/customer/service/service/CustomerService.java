package com.customer.service.service;

import java.util.List;
import java.util.Optional;

import com.customer.service.entity.Customer;

public interface CustomerService {
	
	public List<Customer> getAllCustomers();

    public Optional<Customer> getCustomerById(Long id);

    public Customer addCustomer(Customer customer);

    public Customer updateCustomer(Long id, Customer updatedCustomer);

    public void deleteCustomer(Long id);


}
