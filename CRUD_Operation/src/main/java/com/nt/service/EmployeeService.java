
package com.nt.service;

import com.nt.entity.Employee;
import com.nt.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService{

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

   
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

   
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

  
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

  
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existing = getEmployeeById(id);

        existing.setName(updatedEmployee.getName());
        existing.setEmail(updatedEmployee.getEmail());
        existing.setDepartment(updatedEmployee.getDepartment());

        return repository.save(existing);
    }

 
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }
}







