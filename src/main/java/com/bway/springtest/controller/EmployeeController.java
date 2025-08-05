package com.bway.springtest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.bway.springtest.model.Employee;
import com.bway.springtest.service.DepartmentService;
import com.bway.springtest.service.EmployeeService;

@Controller
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@Autowired
	private DepartmentService deptService;
	
	@GetMapping("/employee")
	public String getEmployee(Model model) {
		List<Employee> employeeList = employeeService.getAllEmployees();
		model.addAttribute("employeeList",employeeList);
		return "Employee/EmployeeForm";
		
	}
	
	@PostMapping("/employee")
	public String postEmployee(@ModelAttribute Employee emp) {
		
		employeeService.addEmployee(emp);
		return "redirect:/employeeList";
	}
	
	@GetMapping("/employeeList")
	public String getAll(Model model) {
		model.addAttribute("eList",employeeService.getAllEmployees());
		return "/Employee/EmployeeListForm";
	}
	
	@GetMapping("/emp/delete")
	public String delete(@RequestParam Long id) {
		
			employeeService.deleteEmployee(id);
		return "redirect:/employeeList";
	}
	
	@GetMapping("/emp/edit")
	public String edit(@RequestParam Long id, Model model) {
		
		model.addAttribute("eModel",employeeService.getEmployeeById(id));
		model.addAttribute("dList", deptService.getAllDepts());
		return "/Employee/Employee-edit";
	}
	
	@PostMapping("/emp/update")
	public String update(@ModelAttribute Employee emp) {
		
		employeeService.updateEmployee(emp);
		return "redirect:/employeeList";
	}
}
