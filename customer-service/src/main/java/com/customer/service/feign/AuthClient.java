package com.customer.service.feign;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
		name = "auth-service", 
		path = "/auth"
		)
public interface AuthClient {

    @PostMapping("/register-customer-login")
    ResponseEntity<?> registerCustomerLogin(@RequestBody Map<String, Object> body);
    
}