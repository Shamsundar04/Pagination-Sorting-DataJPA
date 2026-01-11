package com.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.backend.entity.Employee;
import com.backend.service.EmpServiceImpl;

@RestController
public class EmpController {
	
	@Autowired
	private EmpServiceImpl impl;

	@GetMapping("/page/{page}/size/{size}")
	public Page<Employee> getEmployees(
			@RequestParam(defaultValue = "0") Integer page,
			@RequestParam(defaultValue = "5") Integer size){
		return impl.getEmployees(page, size);
	}
}
