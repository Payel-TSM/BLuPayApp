package com.auth.service.feign;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "admin-service", path = "/admins")
public interface AdminClient {
	
    @GetMapping("/{id}")
    ResponseEntity<Map<String, Object>> getAdminById(@PathVariable Long id);
    
}