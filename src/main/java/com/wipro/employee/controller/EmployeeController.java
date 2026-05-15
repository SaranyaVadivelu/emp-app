package com.wipro.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.employee.entity.Employee;
import com.wipro.employee.service.EmployeeService;


@RequestMapping("/api/v1/employees")
@RestController
public class EmployeeController {
private EmployeeService employeeService;
public EmployeeController(@Autowired EmployeeService employeeService) {
	this.employeeService=employeeService;
}
@PostMapping
public Employee saveEmployee(@RequestBody Employee employee) {
	return employeeService.saveEmployee(employee);
}
@GetMapping("{eid}")
public Employee findEmployeeById(@PathVariable("eid") int id) {
	return employeeService.findEmployeeById(id);
}
@GetMapping("/firstname")
public Employee findByFirstName(@RequestParam String firstName) {
	return employeeService.findByFirstName(firstName);
}
@GetMapping("/firstName/lastName")
public Employee findByEmployeeFirstNameAndLastName(@RequestParam String firstName, @RequestParam String lastName) {
	return employeeService.findByEmployeeFirstNameAndLastName(firstName, lastName);
}
@GetMapping
public List<Employee> findAllEmployee(){
	return employeeService.findAllEmployee();
}
}
