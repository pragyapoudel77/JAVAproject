/*package com.bway.springtest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.bway.springtest.model.Doctor;
import com.bway.springtest.service.UserService;

@Controller
public class DoctorController {
	
	@Autowired
	private DoctorService doctorService;
	
	@GetMapping
	public String listDoctors(Model  model) {
		return "Admins/doctors/list";
	}
	@GetMapping({"/add"})
	public String showAddDoctorForm(Model model) {
		model.addAttribute("doctor",new Doctor());
		return "Admins/doctors/add";
	}
	
	@PostMapping("/add")
	public String addDoctor(@ModelAttribute Doctor doctor) {
		doctorService.saveDoctor(doctor);
		return "redirect:/Admins/doctors";
	}
	

}

*/
