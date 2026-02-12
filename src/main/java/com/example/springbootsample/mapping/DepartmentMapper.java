package com.example.springbootsample.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import com.example.springbootsample.dto.DepartmentDto;
import com.example.springbootsample.entity.Department;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {
	
	void mapDtoToDepartment(DepartmentDto deptDto,@MappingTarget Department dept);
	
	DepartmentDto getDtoFromDepartment(Department dept);

}
