package com.dev.classandobjects;

public class TestEmployee {

	public static void main(String[] args) {
		Employee emp=new Employee();
		
		emp.empId = 111;
		emp.empName = "Bharath";
		
		emp.viewEmpDetails();
		
		Employee emp1=new Employee();
		
		emp1.empId = 222;
		emp1.empName = "Bharath";
		
		emp1.viewEmpDetails();
	}

}
