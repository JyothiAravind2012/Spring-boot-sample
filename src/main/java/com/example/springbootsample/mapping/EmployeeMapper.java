package com.example.springbootsample.mapping;

import java.util.List;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.springbootsample.dto.EmployeeDto;
import com.example.springbootsample.entity.Employee;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
	
	@Mapping(target = "department", ignore=true)
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void mapDtoToEmployee(EmployeeDto empDto , @MappingTarget Employee emp);
	
	
	@Mapping(source = "department.id", target ="deptId")
	@Mapping(source ="department.name", target = "deptName")
	EmployeeDto getDtoFromEmployee(Employee emp);
	
	List<EmployeeDto> getDtoListFromEmployeeList(List<Employee> emp);

}
