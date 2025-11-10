package com.practice.spring.services;

import java.util.List;
import java.util.Optional;

import com.practice.spring.entities.Employee;

public interface EmployeeService {
	public Employee saveEmp(Employee employee);
	public Employee updateEmp(Employee employee);
	public void deleteEmp(Employee employee);
	public Employee findByIdEmp(Long id);
	public List<Employee> findAllEmp();
	public Employee findByUsername(String username);
}
