package com.bway.springtest.service;

import java.util.List;

import com.bway.springtest.model.Employee;

public interface EmployeeService {
	
	void addEmployee(Employee employee);
	
	void deleteEmployee(Long empId);
	
	void updateEmployee(Employee employee);
	
	Employee getEmployeeById(Long empid);
	
	List<Employee> getAllEmployees();
	
	Employee getEmployeeById(int id);
}
