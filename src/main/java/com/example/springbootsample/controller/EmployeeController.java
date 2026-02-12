package com.example.springbootsample.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootsample.dto.EmployeeDto;
import com.example.springbootsample.exception.SampleException;
import com.example.springbootsample.service.EmployeeService;
import com.example.springbootsample.validation.CreateGroup;
import com.example.springbootsample.validation.UpdateGroup;

import jakarta.validation.groups.Default;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}

	@PostMapping("/add")
	public ResponseEntity<EmployeeDto> addEmployee(
			@Validated({ CreateGroup.class, Default.class }) @RequestBody EmployeeDto empDto) {

		empDto = employeeService.addEmployee(empDto);
		if (null != empDto) {
			return new ResponseEntity<>(empDto, HttpStatus.CREATED);
		} else {
			throw new SampleException("ERROR", "Employee save Failed");
		}
	}

	@GetMapping("/list")
	public ResponseEntity<List<EmployeeDto>> getAllEmployees() {

		List<EmployeeDto> empList = employeeService.getAllEmployees();
		if (!CollectionUtils.isEmpty(empList)) {
			return new ResponseEntity<>(empList, HttpStatus.FOUND);
		} else {
			throw new SampleException("ERROR", "List Empty");
		}
	}

	@GetMapping("/employee/{id}")
	public ResponseEntity<EmployeeDto> getEmployee(@PathVariable("id") Long empId) {

		EmployeeDto empDto = employeeService.getEmployeeById(empId);
		return new ResponseEntity<>(empDto, HttpStatus.FOUND);
	}

	@DeleteMapping("/employee/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long empId) {

		employeeService.deleteEmployeeById(empId);
		return new ResponseEntity<>("Deleted", HttpStatus.OK);
	}

	@PutMapping("/update")
	public ResponseEntity<EmployeeDto> updateEmployee(
			@Validated({ UpdateGroup.class, Default.class }) @RequestBody EmployeeDto empDto) {
		empDto = employeeService.updateEmployee(empDto);
		if (null != empDto) {
			return new ResponseEntity<>(empDto, HttpStatus.OK);
		} else {
			throw new SampleException("ERROR", "Employee Update Failed");
		}
	}

}
