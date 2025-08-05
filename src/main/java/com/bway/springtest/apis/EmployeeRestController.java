package com.bway.springtest.apis;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bway.springtest.model.Employee;
import com.bway.springtest.service.EmployeeService;

import jakarta.websocket.server.PathParam;

@RestController
public class EmployeeRestController {
	
	@Autowired
	private EmployeeService empService;
	
	
	/*
	 * JSON: 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * */
	
	
	
	
	@GetMapping("/api/emp/list")
	public List<Employee> getEmpls() {
		return empService.getAllEmployees();
	}
	
	@PostMapping("/api/emp/add")
	public String add(@RequestBody Employee emp) {
		
		
		empService.addEmployee(emp);
		return "add success";
	}
	
	
	@GetMapping("/api/emp/{id}")
	public Employee getOneEmp(@PathVariable Long id) {
		
		return empService.getEmployeeById(id);
	}
	
	@PutMapping("/api/emp/update")
	public String update(@RequestBody Employee emp) {
		empService.updateEmployee(emp);
		return "update success";
	}
	
	@DeleteMapping("/api/emp/delete/{id}")
	public String delete(@PathVariable Long id) {
		empService.deleteEmployee(id);
		return "delete success";
	}
	
	
}
