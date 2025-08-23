package com.servicereq.service.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.servicereq.service.entity.ServiceRequest;
import com.servicereq.service.service.ServiceRequestService;

import java.util.List;

@RestController
@RequestMapping("/service-requests")
public class ServiceRequestController {

    private final ServiceRequestService service;

    public ServiceRequestController(ServiceRequestService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ServiceRequest> createRequest(@RequestBody ServiceRequest request) {
        return ResponseEntity.ok(service.createServiceRequest(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRequest> getRequestById(@PathVariable Long id) {
        return service.getServiceRequestById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<ServiceRequest>> getAllRequests() {
        return ResponseEntity.ok(service.getAllServiceRequests());
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<ServiceRequest>> getRequestsByCustomerId(@PathVariable Long customerId) {
        return ResponseEntity.ok(service.getServiceRequestsByCustomerId(customerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceRequest> updateRequest(
            @PathVariable Long id,
            @RequestBody ServiceRequest requestDetails) {
        return ResponseEntity.ok(service.updateServiceRequest(id, requestDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRequest(@PathVariable Long id) {
        service.deleteServiceRequest(id);
        return ResponseEntity.noContent().build();
    }
}
