package com.dev.collectionsdemo;
import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListDemo {

public static void main(String[] args) {
			
			LinkedList<Employee> linkEmp = new LinkedList<>();
			Employee emp1 = new Employee(111, "Nandu", 45, 45678.00);
			Employee emp2 = new Employee(222, "Venky", 46, 35678.00);
			Employee emp3 = new Employee(333, "Uma", 50, 98678.00);
		
			linkEmp.add(emp1);
			linkEmp.add(emp2);
			linkEmp.add(emp3);
			
			
		Iterator<Employee> iterator = linkEmp.iterator();
		while(iterator.hasNext())
		{
			Employee next = iterator.next();
			System.out.println(next.empId);
			System.out.println(next.empName);
			System.out.println(next.age);
			System.out.println(next.salary);
		}
		
		}

	}