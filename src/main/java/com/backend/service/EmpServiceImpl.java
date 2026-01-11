package com.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.backend.entity.Employee;
import com.backend.repository.EmployeeRepository;

@Service
public class EmpServiceImpl implements EmpService {

	@Autowired
	private EmployeeRepository repository;

	@Override
	public Page<Employee> getEmployees(Integer page, Integer size) {
		PageRequest request = PageRequest.of(page, size);
		return repository.findAll(request);
	}
}
