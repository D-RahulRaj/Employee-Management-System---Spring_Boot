package com.employee.dao;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.employee.entity.EmployeeDetails;
import com.employee.repository.EmployeeRepository;

/* @Repository is used to specify the class is used to perform the CURD operations by depending on the Repository
 * And also used to create the bean for the DAO classes */
@Repository
public class EmployeeDAO {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	public EmployeeDetails insertEmployeeDetails(EmployeeDetails employeeDetails) {
		// Insertion
		return employeeRepository.save(employeeDetails);
	}
	
	public List<EmployeeDetails> getAllEmployeeDetails() {
		return employeeRepository.findAll();
	}
}
