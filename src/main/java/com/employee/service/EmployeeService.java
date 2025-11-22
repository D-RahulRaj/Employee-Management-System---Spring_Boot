package com.employee.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.employee.dao.EmployeeDAO;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeDAO employeeDAO;
	@Autowired
	private ModelMapper modelMapper;
	public void employeeRegistration(EmployeeDetailsDTO employeeDetailsDTO){
		
		EmployeeDetails employeeDetails = modelMapper.map(employeeDetailsDTO, EmployeeDetails.class);
		employeeDAO.insertEmployeeDetails(employeeDetails);
	}
	
	public List<EmployeeDetails> allEmployeeDetails() {
		return employeeDAO.getAllEmployeeDetails();
	}
}
