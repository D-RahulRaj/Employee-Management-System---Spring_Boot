package com.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import com.employee.dto.EmployeeDetailsDTO;
import com.employee.entity.EmployeeDetails;
import com.employee.service.EmployeeService;
import jakarta.validation.Valid;

@Controller
public class EmployeeController {
	
	private final EmployeeService employeeService;
	
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}
	
	
	@RequestMapping("/RegistrationPage")
	public String employeeRegistrationPage(Model model) {
		model.addAttribute("employeedetails", new EmployeeDetailsDTO());
		return "EmployeeRegistration";
	}
	
	@RequestMapping("/Registration")
	public String employeeRegistration(@Valid EmployeeDetailsDTO employeeDetailsDTO) {
		
		System.out.println(employeeDetailsDTO);
		employeeService.employeeRegistration(employeeDetailsDTO);
		return "redirect:/getAllEmployeeDetails";
	}
	
	@RequestMapping("/getAllEmployeeDetails")
	public String getAllEmployeeDetails(Model model) {
		List<EmployeeDetails> allEmployeeDetails = employeeService.allEmployeeDetails();
		model.addAttribute("allemployeedetails", allEmployeeDetails);
		return "DisplayAllEmployeeDetails";
	}
}
