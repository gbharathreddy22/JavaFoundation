package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {
	
	//Array list has the array data structure implemented on the background
	//When we need to store dynamic amount of values then we go for collections
	//Accessing the data from collections is much faster
	//Data aggregations or manipulate the data ..it is slower when compared to linked list
	
	//ArrayList is resizable
	//Insertion and removal at particular index
	//Allows duplicate elements
	
	//ArrayList al=new ArrayList(); -> in this we can add anytype of data 
	
	
	public static void main(String[] args) {
		
		//type safety.. it only allows us to insert only the mentioned data types
		
		//ArrayList<Integer> al = new ArrayList<>();// isntead of this we can upcast this from the super class..noted below
		List <Integer> al=new ArrayList<>();
		
		al.add(10);
		al.add(20);
		al.add(30);
		
		System.out.println(al.size());
		
		al.add(50);
		al.add(60);
		al.add(90);
		System.out.println(al.size());
		//the size is changed dynamically and it has no fixed size
		System.out.println(al.indexOf(60));
		System.out.println(al.isEmpty());
		System.out.println(al);
		al.remove(5);
		System.out.println(al);
		
		al.add(3,100);
		System.out.println(al);
		
		ArrayList<Integer> al1=new ArrayList<>();
		al1.add(12);
		al1.add(24);
		al1.add(15);
		
		al.addAll(al1); //adding of collection to collection at the end
		System.out.println(al);
		System.out.println("--------");
		al.addAll(3, al1); //adding of collection at the particular index
		System.out.println(al);
		
		
		//for loop
		for(int i : al) {
			System.out.println(i);
			//we also have get method al.get(index) to get element at particular index
		}
		System.out.println("--------");
		//while loop
		int j=0;
		while(j<al.size()) {
			System.out.println(al.get(j));
			j++;
		}
		System.out.println("--------");
		//using iterator -- >iterable interface
		Iterator<Integer> iterator=al.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}

}
