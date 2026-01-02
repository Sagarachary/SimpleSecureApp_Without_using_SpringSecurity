package com.example.demo.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RestControllerDemo {
	
	@GetMapping("/pub")
	public Map<String, String> showData() {
		Map<String, String> response = new HashMap<>();
		response.put("Message", "Hello");
		response.put("role", "user");
		return response;
	}
	
	@GetMapping("/admin")
	public Map<String, String> adminData() {
		Map<String, String> response = new HashMap<>();
		response.put("Message", "Hello");
		response.put("role", "Admin");
		return response;
	}
	
	@GetMapping("/superadmin")
	public Map<String, String> superadminData() {
		Map<String, String> response = new HashMap<>();
		response.put("Message", "Hello");
		response.put("role", "SuperAdmin");
		return response;
	}
	

}


