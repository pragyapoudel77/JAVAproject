package com.bway.springtest.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bway.springtest.model.Employee;
import com.bway.springtest.repository.EmployeeRepository;
import com.bway.springtest.service.EmployeeService;
@Service
public class EmployeeServiceImpl implements EmployeeService{
	
	@Autowired
	private EmployeeRepository empRepo;
	
	

	@Override
	public void addEmployee(Employee employee) {
		empRepo.save(employee);
		
	}

	@Override
	public void deleteEmployee(Long empId) {
		empRepo.deleteById(empId);
		
	}

	@Override
	public void updateEmployee(Employee employee) {
		empRepo.save(employee);
		
	}

	@Override
	public Employee getEmployeeById(Long empId) {
		
		return empRepo.findById(empId).orElse(null);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return empRepo.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) {
		// TODO Auto-generated method stub
		return getEmployeeById((long) id);
	}
	
	
	
	
}
