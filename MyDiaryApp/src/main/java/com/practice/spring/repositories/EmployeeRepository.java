package com.practice.spring.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practice.spring.entities.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	/*
	 * public Employee save(Employee employee); public void delete(Employee
	 * employee); public Optional<Employee> findById(Long id); public List<Employee>
	 * findAll();
	 */
	public Employee findByUsername(String username);
	
}
