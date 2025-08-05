package com.bway.springtest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bway.springtest.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
	
}
