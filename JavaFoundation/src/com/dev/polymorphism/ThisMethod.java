package com.dev.polymorphism;

public class ThisMethod {
	
	int val1;
	int val2;
	public ThisMethod(int v1) {
		this.val1=v1;
		System.out.println("Single Argument Constructor for val1");
	
	}
	
	public ThisMethod(int v1,int v2) {
		//this is called constructor chaining
		this(v1);// this is going to invoke the constructor ThisMethod(int v1)
		this.val2=v2;
		System.out.println("Two argument constructor for val1 and val2");
	}
	
	
	
	//display is a non static method
	void display() {
		System.out.println("Welcome to Deloitte");
	}
	
	//invoke is also a non static method
	//static methods can be called without any reference in the same class
	//this keyword can be used to call a non static method from non static method.
	void invoke() {
		this.display(); // this is called method chaining
	}

	public static void main(String[] args) {
		ThisMethod obj = new ThisMethod(10);
		ThisMethod obj1 = new ThisMethod(10,20);
		

	}

}
