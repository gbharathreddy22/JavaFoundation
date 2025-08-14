package com.dev.encapsulation;

import java.time.LocalDate;

public class Employee {

	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private final String companyName = "Deloitte";
	private int age;
	private LocalDate doj;
	
	public Employee(int empId, String empName, String designation, double salary, int age) {
		this.empId = empId;
		this.empName = empName;
		this.designation = designation;
		this.salary = salary;
		this.age = age;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	public LocalDate getDoj() {
		return doj;
	}
	public void setDoj(LocalDate doj) {
		this.doj = doj;
	}
	
	public void setAge(int age) {
		if(age >= 20 && age <= 60)
		{
			this.age = age;
		}
		else
		{
			System.out.println("Incorrect age group");
		}
	}
	public int getAge() {
		return age;
	}
	
	public void viewDetails() {
		System.out.println("Emp ID : "+empId + "EmpName : "+ empName+"Designation : "+designation +"Salary :"+salary+"Age : "+age+"Company Name : "+companyName + "Doj :" + doj);
	}
	
	//getter and setter methods
	
	public double getBonus() {
		return this.salary*0.02;
	}
	
	public double getBonus1() {
		if (this.salary <500000) {
			return this.salary*0.02;
		}
		else if(this.salary > 500000 && this.salary< 800000) {
			return this.salary*0.05;
		}
		else {
			return this.salary*0.06;
		}
	}
	
	
}