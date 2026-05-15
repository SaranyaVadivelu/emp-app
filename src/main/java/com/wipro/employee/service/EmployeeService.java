package com.wipro.employee.service;

import java.util.List;

import com.wipro.employee.entity.Employee;

public interface EmployeeService {
	public Employee saveEmployee(Employee employee);
	public Employee findEmployeeById(int id);
	public List<Employee> findAllEmployee();
	public Employee findByFirstName(String firstName);
	public Employee findByEmployeeFirstNameAndLastName(String firstName, String lastName);
}
