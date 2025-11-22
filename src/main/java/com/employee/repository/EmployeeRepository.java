package com.employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.employee.entity.EmployeeDetails;

public interface EmployeeRepository extends JpaRepository<EmployeeDetails, Integer>{
	
}
