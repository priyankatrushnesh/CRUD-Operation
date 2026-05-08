package com.springboot.restapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.springboot.restapi.model.Employee;
import com.springboot.restapi.service.Employee_Service;


@RestController
@RequestMapping("/api/employee")
public class Employee_Controller {

	@Autowired
    private Employee_Service employee_Service;
	
	// CREATE → POST
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employee_Service.createEmployee(employee);
    }

    // READ ALL → GET
    @GetMapping
    public List<Employee> getAllEmployee() {
        return employee_Service.getAllEmployee();
    }

    // READ ONE → GET by ID
    @GetMapping("/{id}")
    public Optional<Employee> getEmployeeById(@PathVariable Long id) {
        return employee_Service.getEmployeeById(id);
    }

    // UPDATE → PUT
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return employee_Service.updateEmployee(id, employee);
    }

    // DELETE → DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employee_Service.deleteEmployee(id);
        return "Employee deleted successfully!";
    }
}
	
