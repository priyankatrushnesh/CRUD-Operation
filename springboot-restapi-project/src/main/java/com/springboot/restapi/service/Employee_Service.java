package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.restapi.model.Employee;
import com.springboot.restapi.repository.Employee_Repository;

@Service
public class Employee_Service {

		@Autowired
		private Employee_Repository employee_Repository;
		
		// Create new student
		    public Employee createEmployee(Employee employee) {
		        return employee_Repository.save(employee);
		    }
		
		   // Update student
		public Employee updateEmployee(Long id, Employee updatedEmployee) {
		    Employee employee = employee_Repository.findById(id)
		            .orElseThrow(() -> new RuntimeException("Employee not found"));
		    employee.setName(updatedEmployee.getName());
		    employee.setEmail(updatedEmployee.getEmail());
		    employee.setPhone(updatedEmployee.getPhone());
		    return employee_Repository.save(employee);
		}
		
		// Get all students
		public List<Employee> getAllEmployee() {
		    return employee_Repository.findAll();
		}
		
		// Get student by ID
		    public Optional<Employee> getEmployeeById(Long id) {
		        return employee_Repository.findById(id);
		    }
		    
		 // Delete student
		public void deleteEmployee(Long id) {
		    employee_Repository.deleteById(id);
		}
}
