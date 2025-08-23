package com.customer.service.service;

import com.customer.service.entity.Customer;
import com.customer.service.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repo;

    public CustomerServiceImpl(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return repo.findById(id);
    }

    public Customer addCustomer(Customer customer) {
        return repo.save(customer);
    }

    public Customer updateCustomer(Long id, Customer updatedCustomer) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setCustomerName(updatedCustomer.getCustomerName());
                    existing.setNationalIdType(updatedCustomer.getNationalIdType());
                    existing.setNationalId(updatedCustomer.getNationalId());
                    existing.setAddress(updatedCustomer.getAddress());
                    existing.setEmail(updatedCustomer.getEmail());
                    existing.setDob(updatedCustomer.getDob());
                    existing.setContactNo(updatedCustomer.getContactNo());
                    existing.setBranchId(updatedCustomer.getBranchId());
                    existing.setLoginId(updatedCustomer.getLoginId());
                    existing.setAccountId(updatedCustomer.getAccountId());
                    existing.setLoanId(updatedCustomer.getLoanId());
                    existing.setServiceRequestId(updatedCustomer.getServiceRequestId());
                    return repo.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Customer not found with id " + id));
    }

    public void deleteCustomer(Long id) {
        repo.deleteById(id);
    }
}
