package com.bway.springtest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RequestController {
		
		@GetMapping("/requests")
		public String getRequest(){
			return "requests";
		}
}
