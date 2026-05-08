package com.springboot.restapi.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springboot.restapi.model.Student;
import com.springboot.restapi.repository.Student_Repository;

@Service
public class Student_Service {

		@Autowired
		private Student_Repository studentRepository;
		
		// Create new student
		    public Student createStudent(Student student) {
		        return studentRepository.save(student);
		    }
		
		   // Update student
		public Student updateStudent(Long id, Student updatedStudent) {
		    Student student = studentRepository.findById(id)
		            .orElseThrow(() -> new RuntimeException("Student not found"));
		    student.setName(updatedStudent.getName());
		    student.setEmail(updatedStudent.getEmail());
		    student.setPhone(updatedStudent.getPhone());
		    return studentRepository.save(student);
		}
		
		// Get all students
		public List<Student> getAllStudents() {
		    return studentRepository.findAll();
		}
		
		// Get student by ID
		    public Optional<Student> getStudentById(Long id) {
		        return studentRepository.findById(id);
		    }
		    
		 // Delete student
		public void deleteStudent(Long id) {
		    studentRepository.deleteById(id);
		}
}
