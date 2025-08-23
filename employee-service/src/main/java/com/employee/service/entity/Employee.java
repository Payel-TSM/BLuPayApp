package com.employee.service.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

import java.sql.Date;

@Entity
@Table(name = "EMPLOYEE")
public class Employee {

    @Id
    @Column(name = "EMPLOYEE_ID")
    //@NotNull(message = "Employee ID cannot be null")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    @Column(name = "EMPLOYEE_NAME", nullable = false)
    private String employeeName;

    @Column(name = "DESIGNATION", nullable = false)
    private String designation;

    @Column(name = "EMAIL")
    @Email(message = "Invalid email format")
    private String email;

    @Column(name = "PHONE")
    @Pattern(regexp = "\\d{10}", message = "Must be a 10-digit number")
    private String phone;

    @Column(name = "HIRE_DATE")
    private Date hireDate;

    @Column(name = "SALARY")
    private Double salary;

    @Column(name = "BRANCH_ID")  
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
