package com.dev.interfaces;

public interface Bank {
	
	//we cannot create an object instance for an interface
	//constructor,static, final methods cannot be overridden
	
	int minBalance = 1000; // variable inside the interface is static and final basically
	//purpose of interface is to achieve 100% abstraction -- by creating abstract methods
	//abstract keyword is not required.. implicitly it is treated as abstract 
	
	public void credit();
	public void debit();
	public void calcInterest();
	
	public static void staticMethodDemo() {
		System.out.println("Im a static method inside bank interface");
	}
	
	public default void defaultMethodDemo() {
		System.out.println("Im a Default method inside bank interface");
	}
	
	//only static and default methods only can have method description in interfaces
	//constructors cannot be created in interfaces, so we cannot create objects
}
