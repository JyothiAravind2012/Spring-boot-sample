package com.example.springbootsample.validation;

import org.springframework.stereotype.Component;

import com.example.springbootsample.repository.EmployeeRepo;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

@Component
public class UserNameValidator implements ConstraintValidator<ValidUserName, String>{

	private final EmployeeRepo employeeRepo;
		
	public UserNameValidator(EmployeeRepo employeeRepo) {
		super();
		this.employeeRepo = employeeRepo;
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if(value== null) return false;
		return !employeeRepo.existsByUserName(value);
	}

}
