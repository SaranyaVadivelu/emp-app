package com.wipro.employee.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.employee.entity.Employee;
import com.wipro.employee.exception.EmployeeIdNotFoundException;
import com.wipro.employee.repository.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeServiceImpl implements EmployeeService{
private EmployeeRepository employeeRepository;
public EmployeeServiceImpl(@Autowired EmployeeRepository employeeRepository) {
	this.employeeRepository = employeeRepository;
}
@Transactional
@Override
public Employee saveEmployee(Employee employee) {
	return employeeRepository.save(employee);
}
@Override
public Employee findEmployeeById(int id) throws EmployeeIdNotFoundException{
	Optional<Employee> optionalContainer=employeeRepository.findById(id);
	if(optionalContainer.isPresent())
	return optionalContainer.get();
	else
		throw new EmployeeIdNotFoundException(id);
}
@Override
public Employee findByFirstName(String firstName){ 
	return employeeRepository.findByFirstName(firstName);
}
@Override
public Employee findByEmployeeFirstNameAndLastName(String firstName, String lastName){ 
	return employeeRepository.findByEmployeeFirstNameAndLastName(firstName, lastName);
}
@Override
public List<Employee> findAllEmployee() {
	return employeeRepository.findAll();
}
}