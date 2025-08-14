package com.dev.collectionsdemo;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;

public class BankHashMap {

	public static void main(String[] args) {
		HashMap<Customer,Account> customerAccDetails=new HashMap<>();
		
		customerAccDetails.put(new Customer(1111,"Bharath"), new Account(123456,2500.0));
		customerAccDetails.put(new Customer(2222,"Bharath1"), new Account(1234567,3500.0));
		customerAccDetails.put(new Customer(3333,"Bharath2"), new Account(1234568,4500.0));
		customerAccDetails.put(new Customer(4444,"Bharath3"), new Account(1234569,5500.0));
		
		
		//to display only customername from customer class and balance from account class
		Set<Entry<Customer,Account>> custDetails=customerAccDetails.entrySet();
		
		for(Entry<Customer,Account> item : custDetails) {
			Customer c=item.getKey();
			Account a =item.getValue();
			
			System.out.println(c.getCustName()+" - "+a.getBalance() );
		}
	}

}
