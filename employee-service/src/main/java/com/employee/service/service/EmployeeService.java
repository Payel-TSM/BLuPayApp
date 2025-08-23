package com.employee.service.service;

import com.employee.service.entity.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeService {
    
    Employee createEmployee(Employee employee);

    Optional<Employee> getEmployeeById(Long employeeId);

    List<Employee> getAllEmployees();

    Employee updateEmployee(Long employeeId, Employee employeeDetails);

    void deleteEmployee(Long employeeId);
}
