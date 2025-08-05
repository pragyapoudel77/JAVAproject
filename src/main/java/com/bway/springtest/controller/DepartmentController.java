package com.bway.springtest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bway.springtest.model.Department;
import com.bway.springtest.service.DepartmentService;

@Controller
public class DepartmentController {
	
	@Autowired
	private DepartmentService deptService;
	
	@GetMapping("/department")
	public String getDepartment() {
		return "Departments/DepartmentForm";
	}
	
	@PostMapping("/department")
	public String postDepartment(@ModelAttribute Department dept ) {
		
		deptService.addDept(dept);
		
		return "/Departments/DepartmentForm";
	}
	
	@GetMapping("/departmentList")
	public String getAll(Model model) {
		model.addAttribute("dList",deptService.getAllDepts());
		return "/Departments/DepartmentListForm";
	}
	
	@GetMapping("/dept/delete")
	public String delete(@RequestParam int id) {
		
			deptService.deleteDept(id);
			
		return "redirect:/departmentList";
	}
	
	@GetMapping("/dept/edit")
	public String edit(@RequestParam int id, Model model) {
		
		model.addAttribute("dModel",deptService.getDeptById(id));
		return "/Departments/department-edit";
	}
	
	@PostMapping("/dept/update")
	public String update(@ModelAttribute Department dept) {
		
		deptService.updateDept(dept);
		return "redirect:/departmentList";
	}
	
	
	
	
	
}