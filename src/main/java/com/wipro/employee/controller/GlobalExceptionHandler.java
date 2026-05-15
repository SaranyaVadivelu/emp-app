package com.wipro.employee.controller;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.wipro.employee.dto.response.ErrorResponse;
import com.wipro.employee.exception.EmployeeIdNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(EmployeeIdNotFoundException.class)
	public ResponseEntity<?> employeeIdNotFoundException(EmployeeIdNotFoundException ex, WebRequest request){
	ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.toString(), HttpStatus.NOT_FOUND);
	return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	}
	
}
