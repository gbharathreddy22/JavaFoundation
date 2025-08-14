package com.dev.polymorphism;

import java.time.LocalDate;

public class TestConstructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp=new Employee();

		emp.viewDetails();
		//System.out.println(emp.empId);
		
		Employee emp1 = new Employee("Bharath");
		emp1.viewDetails();
		
		Employee emp2 = new Employee("Bharath", 20.5);
		emp2.viewDetails();
		
		Employee emp3 = new Employee(111,"Bharath","Developer", 20.5,40,LocalDate.of(2025,8,8));
		emp3.viewDetails();

	}

}
