package com.dev.collectionsdemo;


import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class LinkedHashMapDemo {
	
	//thread-safe
	//unordered and unsorted
	//key value pair 

	public static void main(String[] args) {
		LinkedHashMap<String,Integer> marks=new LinkedHashMap<>();
		marks.put("Maths", 88);
		marks.put("Computer", 98);
		marks.put("English", 99);
		marks.put("Science", 108);
		
		System.out.println(marks);
		System.out.println(marks.get("Science"));
		
		for(Entry<String,Integer> mark : marks.entrySet()) {
			System.out.println(mark.getKey()+":"+mark.getValue());
		}
	}

}
