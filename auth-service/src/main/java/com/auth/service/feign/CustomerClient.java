package com.auth.service.feign;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-client", path = "/customers")
public interface CustomerClient {
	
	@GetMapping("/customers/{id}")
    ResponseEntity<Map<String, Object>> getCustomerById(@PathVariable("id") Long id);

}
