package com.example.springbootsample.service;

import java.util.List;

import com.example.springbootsample.dto.EmployeeDto;

public interface EmployeeService {

	EmployeeDto addEmployee(EmployeeDto empDto);

	List<EmployeeDto> getAllEmployees();

	EmployeeDto getEmployeeById(Long empId);

	void deleteEmployeeById(Long empId);

	EmployeeDto updateEmployee(EmployeeDto empDto);

}
