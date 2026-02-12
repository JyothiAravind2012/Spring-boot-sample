package com.example.springbootsample.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.springbootsample.entity.Department;

@Repository
public interface DepartmentRepo extends JpaRepository<Department, Long>{

}
