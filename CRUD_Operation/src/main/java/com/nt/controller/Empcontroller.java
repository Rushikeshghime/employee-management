
package com.nt.controller;

import java.util.List;


import org.springframework.web.bind.annotation.*;



import com.nt.entity.Employee;
import com.nt.service.EmployeeService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/employees")
public class Empcontroller{

    private final EmployeeService service;

    public Empcontroller (EmployeeService service) {
        this.service = service;
    }

   
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return service.createEmployee(employee);
    }


    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

  
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

  
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id,
                                   @RequestBody Employee employee) {
        return service.updateEmployee(id, employee);
    }


    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "Employee deleted successfully";
    }
}



