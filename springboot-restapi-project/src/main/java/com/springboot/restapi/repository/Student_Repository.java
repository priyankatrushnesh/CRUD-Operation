package com.springboot.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.restapi.model.Student;

public interface Student_Repository extends JpaRepository<Student, Long> {

	// JpaRepository gives you all CRUD methods for free!
}
