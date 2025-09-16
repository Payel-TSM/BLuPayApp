package com.customer.service.controller;

import com.customer.service.entity.Customer;
import com.customer.service.feign.AuthClient;
import com.customer.service.repository.CustomerRepository;
import com.customer.service.service.CustomerService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/customers")
public class CustomerController {

	@Autowired
    private CustomerService service;
    

    @Autowired
    private AuthClient authClient;
    
    @Autowired
    private CustomerRepository customerRepository;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Customer> add(@Valid @RequestBody Customer customer) {
        return ResponseEntity.ok(service.addCustomer(customer));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<Customer>> getAll() {
        return ResponseEntity.ok(service.getAllCustomers());
    }

    // READ ONE
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return service.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @Valid @RequestBody Customer updated) {
        return ResponseEntity.ok(service.updateCustomer(id, updated));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
    
    
    

    //Register Customer (Employee action)
    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@RequestBody Map<String, Object> body) {
        Customer customer = new Customer();

        //Set fields according to your Customer entity
        customer.setCustomerName((String) body.get("customerName"));
        customer.setNationalIdType((String) body.get("nationalIdType"));
        customer.setNationalId((String) body.get("nationalId"));
        customer.setAddress((String) body.get("address"));
        customer.setEmail((String) body.get("email"));

        if (body.get("dob") != null) {
            try {
                Date dob = new SimpleDateFormat("yyyy-MM-dd").parse((String) body.get("dob"));
                customer.setDob(dob);
            } catch (Exception e) {
                return ResponseEntity.badRequest().body(Map.of("error", "Invalid date format, use yyyy-MM-dd"));
            }
        }

        customer.setContactNo((String) body.get("contactNo"));
        customer.setBranchId(Long.valueOf(body.get("branchId").toString()));

        // These foreign keys (loginId, accountId, loanId, serviceRequestId) 
        // will usually be set later, after related entities are created.
        customer.setLoginId(null);
        customer.setAccountId(null);
        customer.setLoanId(null);
        customer.setServiceRequestId(null);

        Customer savedCustomer = customerRepository.save(customer);

        //Call auth-service to create login
        Map<String, Object> loginReq = new HashMap<>();
        loginReq.put("username", body.get("username"));
        loginReq.put("password", body.get("password"));
        loginReq.put("role", "CUSTOMER");
        loginReq.put("customerId", savedCustomer.getCustomerId());

        ResponseEntity<?> loginResponse = authClient.registerCustomerLogin(loginReq);

        //Now update customer with loginId (from auth-service response)
        if (loginResponse.getBody() instanceof Map<?, ?> responseMap && ((Map<?, ?>) responseMap).get("loginId") != null) {
            Long loginId = Long.valueOf(((Map<?, ?>) responseMap).get("loginId").toString());
            savedCustomer.setLoginId(loginId);
            savedCustomer = customerRepository.save(savedCustomer);
        }

        return ResponseEntity.ok(savedCustomer);
    }

}
