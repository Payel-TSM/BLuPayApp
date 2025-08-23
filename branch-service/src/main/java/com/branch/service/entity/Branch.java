package com.branch.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "BRANCHS") 
public class Branch {

    @Id
    @Column(name = "BRANCH_ID")
    @NotNull(message = "Field cannot be null")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long branchId;

    @Column(name = "BRANCH_NAME")
    private String branchName;

    @Column(name = "LOCATION")
    private String location;

    @Column(name = "IFSC_CODE")
    @NotNull(message = "Field cannot be null")
    private String ifscCode;

    @Column(name = "PHONE_NO")
    @Pattern(regexp = "\\d{10}", message = "Must be a 10-digit number")
    private String phoneNo;

    // Constructors
    public Branch() {}

    public Branch(Long branchId, String branchName, String location, String ifscCode, String phoneNo) {
        this.branchId = branchId;
        this.branchName = branchName;
        this.location = location;
        this.ifscCode = ifscCode;
        this.phoneNo = phoneNo;
    }

	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

    
}
