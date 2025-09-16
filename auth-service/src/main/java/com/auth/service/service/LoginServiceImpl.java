package com.auth.service.service;

import com.auth.service.entity.Login;
import com.auth.service.feign.AdminClient;
import com.auth.service.feign.CustomerClient;
import com.auth.service.feign.EmployeeClient;
import com.auth.service.repository.LoginRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private LoginRepository loginRepository;
    
    @Autowired
    private CustomerClient customerClient;
    
    @Autowired
    private EmployeeClient employeeClient;
    
    @Autowired
    private AdminClient adminClient;

    @Override
    public Login createLogin(Login login) {
    	validateAuthDependencies(login);
        return loginRepository.save(login);
    }

    @Override
    public Login getLoginById(Long id) {
        return loginRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Login not found with id: " + id));
    }

    @Override
    public List<Login> getAllLogins() {
        return loginRepository.findAll();
    }

    @Override
    public Login updateLogin(Long id, Login login) {
    	
    	validateAuthDependencies(login);
    	
        Login existing = loginRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Login not found with id: " + id));

        existing.setUsername(login.getUsername());
        existing.setPassword(login.getPassword());
        existing.setRole(login.getRole());
        existing.setLastLogin(login.getLastLogin());
        existing.setSessionToken(login.getSessionToken());
        existing.setCustomerId(login.getCustomerId());
        existing.setEmployeeId(login.getEmployeeId());

        return loginRepository.save(existing);
    }

    @Override
    public void deleteLogin(Long id) {
        if (!loginRepository.existsById(id)) {
            throw new RuntimeException("Login not found with id: " + id);
        }
        loginRepository.deleteById(id);
    }

    @Override
    public Login findByUsername(String username) {
        return loginRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Login not found with username: " + username));
    }
    
    

    @Override
    public void validateAuthDependencies(Login login) {
        String role = login.getRole();

        if ("CUSTOMER".equalsIgnoreCase(role)) {
            if (login.getCustomerId() == null) {
                throw new RuntimeException("CustomerId is required for role CUSTOMER!");
            }
            ResponseEntity<Map<String, Object>> response = customerClient.getCustomerById(login.getCustomerId());
            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RuntimeException("Customer not found with ID: " + login.getCustomerId());
            }
            System.out.println("Customer validated: " + response.getBody());
        } 
        else if ("EMPLOYEE".equalsIgnoreCase(role)) {
            if (login.getEmployeeId() == null) {
                throw new RuntimeException("EmployeeId is required for role EMPLOYEE!");
            }
            ResponseEntity<Map<String, Object>> response = employeeClient.getEmployeeById(login.getEmployeeId());
            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RuntimeException("Employee not found with ID: " + login.getEmployeeId());
            }
            System.out.println("Employee validated: " + response.getBody());
        } 
        else if ("ADMIN".equalsIgnoreCase(role)) {
            if (login.getAdminId() == null) {
                throw new RuntimeException("AdminId is required for role ADMIN!");
            }
            ResponseEntity<Map<String, Object>> response = adminClient.getAdminById(login.getAdminId());
            if (!response.getStatusCode().is2xxSuccessful() || response.getBody() == null) {
                throw new RuntimeException("Admin not found with ID: " + login.getAdminId());
            }
            System.out.println("Admin validated: " + response.getBody());
        } 
        else {
            throw new RuntimeException("Invalid role: " + role + ". Allowed roles: CUSTOMER, EMPLOYEE, ADMIN.");
        }
    }

}
