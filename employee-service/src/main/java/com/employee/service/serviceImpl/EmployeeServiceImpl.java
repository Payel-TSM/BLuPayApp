package com.employee.service.serviceImpl;

import com.employee.service.entity.Employee;
import com.employee.service.repository.EmployeeRepository;
import com.employee.service.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Optional<Employee> getEmployeeById(Long employeeId) {
        return employeeRepository.findById(employeeId);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee updateEmployee(Long employeeId, Employee employeeDetails) {
        return employeeRepository.findById(employeeId).map(emp -> {
            emp.setEmployeeName(employeeDetails.getEmployeeName());
            emp.setDesignation(employeeDetails.getDesignation());
            emp.setEmail(employeeDetails.getEmail());
            emp.setPhone(employeeDetails.getPhone());
            emp.setHireDate(employeeDetails.getHireDate());
            emp.setSalary(employeeDetails.getSalary());
            emp.setBranchId(employeeDetails.getBranchId());
            return employeeRepository.save(emp);
        }).orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        if (!employeeRepository.existsById(employeeId)) {
            throw new RuntimeException("Employee not found with id: " + employeeId);
        }
        employeeRepository.deleteById(employeeId);
    }
}
