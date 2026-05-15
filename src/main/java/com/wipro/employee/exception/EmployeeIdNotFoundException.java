package com.wipro.employee.exception;

public class EmployeeIdNotFoundException extends RuntimeException{
private int id;
public EmployeeIdNotFoundException(int id) {
	this.id=id;
}
@Override
public String toString() {
	return "EmployeeId " + id + "is not found";
	
}
}
