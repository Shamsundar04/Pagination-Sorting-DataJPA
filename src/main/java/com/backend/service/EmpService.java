package com.backend.service;

import org.springframework.data.domain.Page;

import com.backend.entity.Employee;

public interface EmpService {
	public Page<Employee> getEmployees(Integer page, Integer size);
}
