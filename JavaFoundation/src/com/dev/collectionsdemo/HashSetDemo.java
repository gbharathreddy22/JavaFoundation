package com.dev.collectionsdemo;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
	
	//cointains only unique values
	//order of the value : it may or may not maintain as the insertion order ..based on hashvalues

	public static void main(String[] args) {
		HashSet<Integer> hs=new HashSet<>();
		
		hs.add(100);
		hs.add(200);
		hs.add(300);
		System.out.println(hs);
		
		hs.add(100);
		System.out.println(hs); //duplicate elements is not allowed
		
		hs.add(1030);
		hs.add(2010);
		hs.add(3050);
		
		Iterator<Integer> iter=hs.iterator();
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}
		
		HashSet<Employee> hsemp = new HashSet<>();
		
		Employee emp1=new Employee(111,"Bhrath",45,4500.0);
		Employee emp2=new Employee(222,"Bharath",60,45000.0);
		Employee emp3=new Employee(333,"Bhrath1",70,450000.0);
		
		hsemp.add(emp1);
		hsemp.add(emp2);
		hsemp.add(emp3);
		
		Iterator<Employee> iterator = hsemp.iterator();
		while(iterator.hasNext()) {
			Employee next=iterator.next();
			System.out.println(next.empId);
			System.out.println(next.empName);
			System.out.println(next.age);
			System.out.println(next.salary);
		}
	}

}
