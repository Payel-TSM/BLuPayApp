package com.servicereq.service.service.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.servicereq.service.entity.ServiceRequest;
import com.servicereq.service.repository.ServiceRequestRepository;
import com.servicereq.service.service.ServiceRequestService;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceRequestServiceImpl implements ServiceRequestService {

	@Autowired
    private ServiceRequestRepository repository;

    public ServiceRequestServiceImpl(ServiceRequestRepository repository) {
        this.repository = repository;
    }

    @Override
    public ServiceRequest createServiceRequest(ServiceRequest request) {
        return repository.save(request);
    }

    @Override
    public Optional<ServiceRequest> getServiceRequestById(Long requestId) {
        return repository.findById(requestId);
    }

    @Override
    public List<ServiceRequest> getAllServiceRequests() {
        return repository.findAll();
    }

    @Override
    public List<ServiceRequest> getServiceRequestsByCustomerId(Long customerId) {
        return repository.findByCustomerId(customerId);
    }

    @Override
    public ServiceRequest updateServiceRequest(Long requestId, ServiceRequest requestDetails) {
        return repository.findById(requestId).map(existing -> {
            existing.setRequestType(requestDetails.getRequestType());
            existing.setStatus(requestDetails.getStatus());
            existing.setDateCreated(requestDetails.getDateCreated());
            existing.setUpdatedBy(requestDetails.getUpdatedBy());
            existing.setUpdatedAt(requestDetails.getUpdatedAt());
            existing.setCustomerId(requestDetails.getCustomerId());
            return repository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Service Request not found with id: " + requestId));
    }

    @Override
    public void deleteServiceRequest(Long requestId) {
        repository.deleteById(requestId);
    }
}
