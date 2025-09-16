package com.account.service.feign;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "transaction-service", path = "/transactions")
public interface TransactionClient {
	
	@GetMapping("/transactions/{id}")
	ResponseEntity<Map<String, Object>> getTransactionById(@PathVariable("id") String id);

}
