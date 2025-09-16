package com.employee.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.sql.Date;

@Entity
@Table(name = "EMPLOYEE")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EMPLOYEE_ID")
	private Long employeeId;

	@Column(name = "EMPLOYEE_NAME", nullable = false)
	@NotBlank(message = "Employee name is required")
	@Size(min = 2, max = 50, message = "Employee name must be between 2 and 50 characters")
	private String employeeName;

	@Column(name = "DESIGNATION", nullable = false)
	@NotBlank(message = "Designation is required")
	@Size(min = 2, max = 50, message = "Designation must be between 2 and 50 characters")
	private String designation;

	@Column(name = "EMAIL", unique = true, nullable = false)
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;

	@Column(name = "PHONE", unique = true, nullable = false)
	@NotBlank(message = "Phone number is required")
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Phone number must be a valid 10-digit Indian mobile number")
	private String phone;

	@Column(name = "HIRE_DATE", nullable = false)
	@NotNull(message = "Hire date is required")
	@PastOrPresent(message = "Hire date cannot be in the future")
	private Date hireDate;

	@Column(name = "SALARY", nullable = false)
	@NotNull(message = "Salary is required")
	@DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
	private Double salary;

	@Column(name = "BRANCH_ID", nullable = false)
	@NotNull(message = "Branch ID is required")
	@Positive(message = "Branch ID must be a positive number")
	private Long branchId;


    
    public Employee() {}

    public Employee(Long employeeId, String employeeName, String designation, String email,
                    String phone, Date hireDate, Double salary, Long branchId) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        this.email = email;
        this.phone = phone;
        this.hireDate = hireDate;
        this.salary = salary;
        this.branchId = branchId;
    }

	public Long getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(Long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public Date getHireDate() {
		return hireDate;
	}

	public void setHireDate(Date hireDate) {
		this.hireDate = hireDate;
	}

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}

	public Long getBranchId() {
		return branchId;
	}

	public void setBranchId(Long branchId) {
		this.branchId = branchId;
	}
    
    

}
