package com.wipro.employee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.wipro.customer.Customer;
@ComponentScan("com.wipro")
@SpringBootApplication
public class EmployeeAppApplication {

	public static void main(String[] args) {
		ApplicationContext iocContainer=SpringApplication.run(EmployeeAppApplication.class, args);
		Customer customer=iocContainer.getBean("customer",Customer.class);
		System.out.println(customer);
	}

}
