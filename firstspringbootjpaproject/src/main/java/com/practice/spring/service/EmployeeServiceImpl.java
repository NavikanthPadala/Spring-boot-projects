package com.practice.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.spring.entities.Employee;
import com.practice.spring.repository.EmployeeRepository;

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
	public Employee getByIdEmp(Long id) {
		return employeeRepository.findById(id).get();
	}

	@Override
	public List<Employee> gettEmpAll() {
		return employeeRepository.findAll();
	}


}
