package com.example.springbootsample.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.springbootsample.entity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long> {

	@Query("select (count(e)>0) from Employee e where e.userName =:userName")
	boolean existsByUserName(@Param("userName") String userName);

	@Query("select e from Employee e join fetch e.department")
	List<Employee> findAllEmployeeWithDepartment();
}
