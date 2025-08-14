package com.dev.classandobjects;

public class Employee {
	//attributes
	
	int empId;
	String empName;
	
	public void viewEmpDetails() {
		System.out.println(empId + ":" + empName);
	}
/*	
	public static void main(String[] args) {
		
		Employee emp = new Employee();
		emp.empId = 111;
		emp.empName = "Bharath";
		
		System.out.println(emp.empId);
		System.out.println(emp.empName);
		
		emp.viewEmpDetails();
	}*/
}
