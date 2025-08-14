package com.dev.onlineshopping;

public class Customer {
	
	String name;
	String address;
	
	public void login() {
		
		System.out.println("Customer Name :" + name);
		System.out.println("Customer address:" + address);
		System.out.println("Login Successfull");
	}

	public void logout() {
		System.out.println("Customer Name :" + name);
		System.out.println("Customer address:" + address);
		System.out.println("Logout Successfull");
	}
	
	public void selectProduct(String ProductName) {
		System.out.println("Product name :" + ProductName);
	}

}
