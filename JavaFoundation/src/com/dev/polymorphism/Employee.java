package com.dev.polymorphism;

import java.time.LocalDate;

public class Employee {
	
	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private final String companyName = "Deloitte";
	private int age;
	private LocalDate doj;
	
	// Default constructor
	/*public Employee() {
		System.out.println("Default Constructor");
	}*/
	
	// no arg constructor (we can have only no arg constructor or default constructor bcoz of same signature(form))
	public Employee() {
		empId = 111;
	}
	
	//parameterized constructor
	public Employee(String empName) {
		this.empName=empName;
	}
	//we cant have same datatype again as string is used earlier in single argument and can be use din multiple arguments.
	public Employee(String designation, double salary) {
		this.designation=designation;
		this.salary=salary;
	}
	
	
	public Employee(int empId, String empName, String designation, double salary, int age, LocalDate doj) {
		this.empId = empId;
		this.empName = empName;
		this.designation = designation;
		this.salary = salary;
		this.age = age;
		this.doj = doj;
	}

	public void viewDetails() {
		System.out.println("Emp ID : "+empId + "EmpName : "+ empName+"Designation : "+designation +"Salary :"+salary+"Age : "+age+"Company Name : "+companyName + "Doj :" + doj);
	}

}
