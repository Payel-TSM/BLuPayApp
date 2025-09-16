package com.servicereq.service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "SERVICE_REQUEST")
public class ServiceRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "REQUEST_ID")
	private Long requestId;

	@Column(name = "REQUEST_TYPE", nullable = false)
	@NotBlank(message = "Request type is required")
	@Size(min = 3, max = 50, message = "Request type must be between 3 and 50 characters")
	private String requestType;

	@Column(name = "STATUS", nullable = false)
	@NotBlank(message = "Status is required")
	@Pattern(regexp = "^(OPEN|IN_PROGRESS|RESOLVED|CLOSED)$", 
	         message = "Status must be one of: OPEN, IN_PROGRESS, RESOLVED, CLOSED")
	private String status;

	@Column(name = "DATE_CREATED", nullable = false, updatable = false)
	@NotNull(message = "Date created is required")
	@PastOrPresent(message = "Date created cannot be in the future")
	private Date dateCreated;

	@Column(name = "UPDATED_BY")
	@Size(max = 50, message = "Updated by must be less than 50 characters")
	private String updatedBy;

	@Column(name = "UPDATED_AT")
	@PastOrPresent(message = "Updated date cannot be in the future")
	private LocalDateTime updatedAt;

	@Column(name = "CUSTOMER_ID", nullable = false)
	@NotNull(message = "Customer ID is required")
	@Positive(message = "Customer ID must be a positive number")
	private Long customerId;


	public Long getRequestId() {
		return requestId;
	}

	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getDateCreated() {
		return dateCreated;
	}

	public void setDateCreated(Date dateCreated) {
		this.dateCreated = dateCreated;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}
    
    
}
