package com.auth.service.feign;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public interface EmployeeClient {
	
	@GetMapping("/customers/{id}")
    ResponseEntity<Map<String, Object>> getEmployeeById(@PathVariable("id") Long id);

}
