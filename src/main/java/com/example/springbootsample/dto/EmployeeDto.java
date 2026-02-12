package com.example.springbootsample.dto;


import com.example.springbootsample.validation.CreateGroup;
import com.example.springbootsample.validation.UpdateGroup;
import com.example.springbootsample.validation.ValidUserName;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EmployeeDto {

	@NotNull(groups = UpdateGroup.class, message = "Id cannot be Null while updating")
	private Long id;

	@NotBlank(groups = CreateGroup.class, message = "Name cannot be blank")
	@Size(min = 3, max = 20)
	private String name;

	@NotNull(groups = CreateGroup.class, message = "Username cannot be blank while saving")
	@Null(groups = UpdateGroup.class, message = "Username not editable")
	@ValidUserName(groups = CreateGroup.class)
	private String userName;

	@Email
	private String email;

	@Pattern(regexp = "^[987][0-9]{9}$", message = "Invalid phone number")
	private String phoneNo;
	
	@Min(1000)
	@Max(200000)
	private Integer salary;

	private Long deptId;
	
	private String deptName;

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

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public Long getDeptId() {
		return deptId;
	}

	public void setDeptId(Long deptId) {
		this.deptId = deptId;
	}

	public Integer getSalary() {
		return salary;
	}

	public void setSalary(Integer salary) {
		this.salary = salary;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

}
