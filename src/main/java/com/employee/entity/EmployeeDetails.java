package com.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Employee_Details")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int empid;
	@Column(nullable = false,name = "Employee_Name")
	private String empName;
	@Column(nullable = false,unique = true, name = "Employee_Emailid")
	private String empEmail;
	@Column(nullable = false, unique = true, name = "Employee_Mobile_Number")
	private long empMobileNumber;
	@Column(nullable = false)
	private String gender;
	@Column(nullable = false)
	private String address;
	@Column(nullable = false)
	private double salary;
	@Column(nullable = false)
	private int deptno;
}
