package com.dev.collectionsdemo;

import java.util.List;
import java.util.Vector;

public class VectorDemo {
	
	public static void main(String[] args) {
		
		//Vector<Integer> vet=new Vector<>();//normal one
		List<Integer> vet = new Vector<>(); //upcasting
		
		vet.add(10);
		vet.add(100);
		vet.add(1000);
		vet.add(5000);
		
		System.out.println(vet.size());
		System.out.println(vet);
	}

}
