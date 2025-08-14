package com.dev.abstraction;

public class TestEmployee {

	public static void main(String[] args) {
		
		System.out.println("Full time employee");
		FullTimeEmployee emp=new FullTimeEmployee();
		emp.calculateSalary(250);
		
		System.out.println("Part time employee");
		PartTimeEmployee emp1 = new PartTimeEmployee(50);
		emp1.calculateSalary(250);
	}

}
