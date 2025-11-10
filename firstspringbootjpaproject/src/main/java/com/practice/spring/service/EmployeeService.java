package com.practice.spring.service;

import java.util.List;

import com.practice.spring.entities.Employee;

public interface EmployeeService {
	public Employee saveEmp(Employee employee);
	public Employee updateEmp(Employee employee);
	public void deleteEmp(Employee employee);
	public Employee getByIdEmp(Long id);
	public List<Employee> gettEmpAll();
}
