package com.example.springbootsample.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.springbootsample.dto.EmployeeDto;
import com.example.springbootsample.entity.Employee;
import com.example.springbootsample.exception.SampleException;
import com.example.springbootsample.mapping.EmployeeMapper;
import com.example.springbootsample.repository.DepartmentRepo;
import com.example.springbootsample.repository.EmployeeRepo;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepo employeeRepo;
	private final DepartmentRepo departmentRepo;
	private final EmployeeMapper employeeMapper;

	public EmployeeServiceImpl(EmployeeRepo employeeRepo, EmployeeMapper employeeMapper,
			DepartmentRepo departmentRepo) {
		super();
		this.employeeRepo = employeeRepo;
		this.departmentRepo = departmentRepo;
		this.employeeMapper = employeeMapper;
	}

	@Override
	public EmployeeDto addEmployee(EmployeeDto empDto) {
		Employee employee = new Employee();
		employeeMapper.mapDtoToEmployee(empDto, employee);
		return departmentRepo.findById(empDto.getDeptId()).map(dept -> {
			employee.setDepartment(dept);
			return employeeMapper.getDtoFromEmployee(employeeRepo.save(employee));
		}).orElseThrow(() -> new SampleException("ERROR", "Department Not found"));
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {
		return employeeMapper.getDtoListFromEmployeeList(employeeRepo.findAllEmployeeWithDepartment());
	}

	@Override
	public EmployeeDto getEmployeeById(Long empId) {
		return employeeRepo.findById(empId).map(employeeMapper::getDtoFromEmployee)
				.orElseThrow(() -> new SampleException("ERROR", "Employee with given id does not exist"));

	}

	@Override
	public void deleteEmployeeById(Long empId) {
		employeeRepo.findById(empId).ifPresentOrElse(employeeRepo::delete, () -> {
			throw new SampleException("ERROR", "Employee with given id does not exist");
		});
	}

	@Override
	public EmployeeDto updateEmployee(EmployeeDto empDto) {
		return employeeRepo.findById(empDto.getId()).map(emp -> {
			employeeMapper.mapDtoToEmployee(empDto, emp);
			return departmentRepo.findById(empDto.getDeptId()).map(dept -> {
				emp.setDepartment(dept);
				return employeeMapper.getDtoFromEmployee(employeeRepo.save(emp));
			}).orElseThrow(() -> new SampleException("ERROR", "Department Not found"));
		}).orElseThrow(() -> new SampleException("ERROR", "Employee with given id does not exist"));
	}
}
