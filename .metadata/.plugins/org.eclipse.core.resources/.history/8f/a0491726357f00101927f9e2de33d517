package com.servicereq.service.service;

import java.util.List;
import java.util.Optional;

import com.servicereq.service.entity.ServiceRequest;

public interface ServiceRequestService {
    ServiceRequest createServiceRequest(ServiceRequest request);
    Optional<ServiceRequest> getServiceRequestById(Long requestId);
    List<ServiceRequest> getAllServiceRequests();
    List<ServiceRequest> getServiceRequestsByCustomerId(Long customerId);
    ServiceRequest updateServiceRequest(Long requestId, ServiceRequest requestDetails);
    void deleteServiceRequest(Long requestId);
}
