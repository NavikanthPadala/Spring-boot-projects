package com.practice.spring.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.spring.entities.Employee;
import com.practice.spring.repositories.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	public EmployeeRepository getEmployeeRepository() {
		return employeeRepository;
	}

	public void setEmployeeRepository(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee saveEmp(Employee employee) {
	
		return employeeRepository.save(employee);
	}
	@Override
	public Employee updateEmp(Employee employee) {
	
		return employeeRepository.save(employee);
	}

	@Override
	public void deleteEmp(Employee employee) {
		employeeRepository.delete(employee);
		
	}

	@Override
	public Employee findByIdEmp(Long id) {
		return employeeRepository.findById(id).get();
	}

	@Override
	public List<Employee> findAllEmp() {
		return employeeRepository.findAll();
	}

	@Override
	public Employee findByUsername(String username) {
		return employeeRepository.findByUsername(username);
	}

}
