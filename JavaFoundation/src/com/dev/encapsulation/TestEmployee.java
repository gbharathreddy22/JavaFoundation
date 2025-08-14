package com.dev.encapsulation;

import java.time.LocalDate;

public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee emp = new Employee(222, " Nandu ", " dev ",4000000, 20);
		
//		emp.setEmpId(111);
//		System.out.println(emp.getEmpId());
		emp.setAge(30);
//		emp.setEmpName("kim smith");
//		emp.setSalary(3000000);
//		emp.setDesignation("Jr.Developer");
		emp.viewDetails();
		
		double salary= emp.getBonus1();
		System.out.println(salary);
		emp.setDoj(LocalDate.of(2025, 8, 8));
		
		emp.setSalary(emp.getSalary()+emp.getSalary()*0.1); //this also can be done directly from here 
		emp.viewDetails();
	}

}