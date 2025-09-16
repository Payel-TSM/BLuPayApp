package com.account.service.feign;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "card-service", path = "/cards")
public interface CardClient {
	
	@GetMapping("/cards/{id}")
	ResponseEntity<Map<String, Object>> getCardById(@PathVariable("id") String id);

}
