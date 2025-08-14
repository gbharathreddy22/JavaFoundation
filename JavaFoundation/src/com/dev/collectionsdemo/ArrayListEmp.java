package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListEmp {
	

	public static void main(String[] args) {
		ArrayList<Employee> arrEmp = new ArrayList<>();
		Employee emp1=new Employee(111,"Bhrath",45,4500.0);
		Employee emp2=new Employee(222,"Bharath",60,45000.0);
		Employee emp3=new Employee(333,"Bhrath1",70,450000.0);
		
		arrEmp.add(emp1);
		arrEmp.add(emp2);
		arrEmp.add(emp3);
		
		
		System.out.println(arrEmp); //reference id of that objects will be printed
		
		Iterator<Employee> iterator = arrEmp.iterator();
		while(iterator.hasNext()) {
			Employee next=iterator.next();
			System.out.println(next.empId);
			System.out.println(next.empName);
			System.out.println(next.age);
			System.out.println(next.salary);
		}
	}

}
