package com.springboot.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.restapi.model.Employee;

public interface Employee_Repository extends JpaRepository<Employee, Long> {

	// JpaRepository gives you all CRUD methods for free!
}
