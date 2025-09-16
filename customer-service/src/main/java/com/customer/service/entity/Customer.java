package com.customer.service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.*;

import java.util.Date;

@Entity
public class Customer {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    @Column(name = "CUSTOMER_NAME", nullable = false)
    @NotBlank(message = "Customer name is required")
    @Size(min = 2, max = 50, message = "Customer name must be between 2 and 50 characters")
    private String customerName;

    @Column(name = "NATIONAL_ID_TYPE", nullable = false)
    @NotBlank(message = "National ID type is required")
    @Pattern(
        regexp = "AADHAAR|PAN|PASSPORT|DRIVING_LICENSE|VOTER_ID",
        message = "National ID type must be one of: AADHAAR, PAN, PASSPORT, DRIVING_LICENSE, VOTER_ID"
    )
    private String nationalIdType;

    @Column(name = "NATIONAL_ID", unique = true, nullable = false)
    @NotBlank(message = "National ID is required")
    @Size(min = 6, max = 20, message = "National ID must be between 6 and 20 characters")
    private String nationalId;

    @Column(name = "ADDRESS", nullable = false)
    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 200, message = "Address must be between 5 and 200 characters")
    private String address;

    @Column(name = "EMAIL", nullable = false, unique = true)
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @Column(name = "DOB", nullable = false)
    @NotNull(message = "Date of birth is required")
    @Past(message = "Date of birth must be in the past")
    private Date dob;

    @Column(name = "CONTACT_NO", nullable = false, unique = true)
    @NotBlank(message = "Contact number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Contact number must be a valid 10-digit Indian mobile number")
    private String contactNo;
    
    
    
    @NotNull(message = "Branch ID is required")
	@Positive(message = "Branch ID must be a positive number")
	@Column(name = "BRANCH_ID", nullable = false)
	private Long branchId;

	@NotNull(message = "Login ID is required")
	@Positive(message = "Login ID must be a positive number")
	@Column(name = "LOGIN_ID", nullable = false)
	private Long loginId;

	@NotNull(message = "Account ID is required")
	@Positive(message = "Account ID must be a positive number")
	@Column(name = "ACCOUNT_ID", nullable = false)
	private Long accountId;

	@Positive(message = "Loan ID must be a positive number")
	@Column(name = "LOAN_ID")
	private Long loanId;

	@Positive(message = "Service Request ID must be a positive number")
	@Column(name = "SERVICE_REQUEST_ID")
	private Long serviceRequestId;
	
	
	

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getNationalIdType() {
		return nationalIdType;
	}

	public void setNationalIdType(String nationalIdType) {
		this.nationalIdType = nationalIdType;
	}

	public String getNationalId() {
		return nationalId;
	}

	public void setNationalId(String nationalId) {
		this.nationalId = nationalId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getContactNo() {
	    return contactNo;
	}

	public void setContactNo(String contactNo) {
	    this.contactNo = contactNo;
	}


	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}

	public Long getLoginId() {
		return loginId;
	}

	public void setLoginId(Long loginId) {
		this.loginId = loginId;
	}

	public Long getAccountId() {
		return accountId;
	}

	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}

	public Long getLoanId() {
		return loanId;
	}

	public void setLoanId(Long loanId) {
		this.loanId = loanId;
	}

	public Long getServiceRequestId() {
		return serviceRequestId;
	}

	public void setServiceRequestId(Long serviceRequestId) {
		this.serviceRequestId = serviceRequestId;
	}

    
       
}
