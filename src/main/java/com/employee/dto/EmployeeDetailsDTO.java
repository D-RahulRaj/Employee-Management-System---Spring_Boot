package com.employee.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EmployeeDetailsDTO {
	
	private String empName;
	@Email(message = "Invalid EmailId")
	private String empEmail;
	@Min(value = 6000000000l,message="Invalid Mobile Number")@Max(value = 9999999999l,message = "Invalid Mobile Number")
	private long empMobileNumber;
	private double salary;
	private int DeptNo;
	private String address;
	private String gender;
	
}
