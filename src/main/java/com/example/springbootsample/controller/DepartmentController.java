package com.example.springbootsample.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootsample.dto.DepartmentDto;
import com.example.springbootsample.exception.SampleException;
import com.example.springbootsample.service.DepartmentService;

@RestController
@RequestMapping("/dept")
public class DepartmentController {
	
	private final DepartmentService departmentService;
		
	public DepartmentController(DepartmentService departmentService) {
		super();
		this.departmentService = departmentService;
	}

	@PostMapping("/add")
	public ResponseEntity<DepartmentDto> addDepartment(@RequestBody DepartmentDto detpDto) {
		detpDto = departmentService.addDepartment(detpDto);
		if(null!=detpDto) {
			return new ResponseEntity<DepartmentDto>(detpDto, HttpStatus.CREATED);
		}else {
			throw new SampleException("ERROR", "Department save failed");
		}
	}

}
