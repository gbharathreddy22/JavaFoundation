package com.dev.collectionsdemo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;

public class GenericBoundDemo {
	
	// ? - unbound wildcard
	// it is used to accept any type of an object
	//Lower bound restriction : ? super Field(field represents the super class)
	//Upperbound restriction : ? extends field ( field here represents sub class)
			
	
	public static void sample(Collection< ? super Integer> collection) {
		//parse all integer and number(number is a supe class to Integer
	}
	
	public static void sample1(Collection< ? extends Number> collection) {
		//type should be the extended class to Number
	}
	
	public static void studentMethod(Collection<? extends Student> collection) {
		
	}

	public static void main(String[] args) {
		sample(new ArrayList<Integer>());
		//sample(new ArrayList<Double>()); //DOuble is subclass to number ..only super class to intger is allowed
		sample(new ArrayList<Number>());
		sample(new ArrayList<Object>());
		
		
		sample1(new LinkedList<Integer>()); // only the extended i.e subclasses are allowed
		sample1(new LinkedList<Double>());
		sample1(new LinkedList<Byte>());
		sample1(new LinkedList<Short>());
		//sample1(new LinkedList<Boolean>());
		
		//sample1(new LinkedList<String>());
		//sample1(new LinkedList<Object>());
		
		studentMethod(new LinkedList<Student>());
		studentMethod(new LinkedList<Dept>()); // dept extends student ..so allowed
		//studentMethod(new LinkedList<String>());// as it is not extended from student ..so it shows error
		//studentMethod(new LinkedList<Object>());

		
		
		
		
	}

}
