package com.dev.inheritance;

class ClassA{
	//parent class
	int i=10;
	
	public ClassA() {
		System.out.println("Im default constructor for class A");
	}
	public void parentMethod() {
		System.out.println("Class - A Parent Method");
	}
	
}

// is - a relationship
//classB is a child to ClassA
//child class of class A
class ClassB extends ClassA{
	int j=20;
	
	public ClassB() {
		super(); //call the constructor of the parent class into the constructor of child class 
		//the code runs implicitly the super keyword if it is not even mentioned explicitly ..and executes the code
		System.out.println("Im a default constructor for classB");
	}
	public void childMethod() {
		parentMethod(); //whenever child class is called and parent class is executed automatically
		
		System.out.println("Class B - CHild Method");
	}
	public void addition() {
		System.out.println(i+j);
	}
}

//The constructor gets executes itself implicitly
//the constructor of the super class gets executed and then followed by child class and then the methods 

public class SimpleInheritance {

	public static void main(String[] args) {
		
		ClassA obj1 = new ClassA(); //obj1 has-a relationship with classA
		obj1.parentMethod();
		System.out.println("************************");
		ClassB obj= new ClassB();
		obj.childMethod();
		obj.parentMethod(); // parent class method
		obj.addition();
		

		
		//creating a obj to the child class .. it can access the methods of the parent class also 
		//creating the obj for parent class.. we cannot access the child class methods.

	}

}
