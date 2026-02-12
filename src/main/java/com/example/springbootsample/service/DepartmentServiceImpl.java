package com.example.springbootsample.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.springbootsample.dto.DepartmentDto;
import com.example.springbootsample.entity.Department;
import com.example.springbootsample.mapping.DepartmentMapper;
import com.example.springbootsample.repository.DepartmentRepo;

@Service
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRepo departmentRepo;
	private final DepartmentMapper departmentMapper;

	public DepartmentServiceImpl(DepartmentRepo departmentRepo, DepartmentMapper departmentMapper) {
		super();
		this.departmentRepo = departmentRepo;
		this.departmentMapper = departmentMapper;
	}

	@Override
	public DepartmentDto addDepartment(DepartmentDto detpDto) {
		Department dept = new Department();
		departmentMapper.mapDtoToDepartment(detpDto, dept);
		return departmentMapper.getDtoFromDepartment(departmentRepo.save(dept));
	}

}
