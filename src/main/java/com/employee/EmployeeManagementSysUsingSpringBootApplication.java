package com.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/* @SpringBootApplication is the combination of @EnableAutoConfiguration, @ComponentScan, @SpringBootConfiguration
 * It is is used to run Spring Boot Application
 * It is used to Enabble Auto Configuration
 * It is used Scan Component classes
 * It is used to enable the Spring Boot Coonfiguration
 * When @SpringBootApplication is not used we used these rest of the annotations.
 */

//@EnableAutoConfiguration
//@ComponentScan(basePackages = "com.employee")
//@SpringBootConfiguration
@SpringBootApplication
public class EmployeeManagementSysUsingSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementSysUsingSpringBootApplication.class, args);
	}

}
