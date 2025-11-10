package com.practice.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.practice.spring.entities.Employee;
import com.practice.spring.service.EmployeeService;


@Controller
public class HomeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	
	public EmployeeService getEmployeeService() {
		return employeeService;
	}


	public void setEmployeeService(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}


	@GetMapping("/save")
	public String saveEmp(Model model) {
		Employee employee= new Employee("roshan",15.2,"embedded tester","IT");
		employeeService.saveEmp(employee);
		
		String message="The employee id "+employee.getId()+" of name "+employee.getName()+" and exp "+employee.getExp()+" and designation "+employee.getDesignation()+" was saved succesfully";
		
		  model.addAttribute("message",message); 
		  model.addAttribute("employee",employee);
		 
		return "home";
	}
}
