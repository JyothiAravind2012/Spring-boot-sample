package com.example.springbootsample.dto;

import com.example.springbootsample.validation.CreateGroup;
import com.example.springbootsample.validation.UpdateGroup;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DepartmentDto {

	@NotNull(groups = UpdateGroup.class, message = "Id cannot be Null while updating")
	private Long id;
	
	@NotBlank(groups = CreateGroup.class, message = "Name cannot be blank")
	@Size(min = 3, max = 15)
	private String name;
	
	@Size(min = 3, max = 50)
	private String location;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

}
