package com.dev.collectionsdemo;


import java.util.Map.Entry;
import java.util.TreeMap;

public class TreeMapDemo {
	
	//thread-safe
	//unordered and unsorted
	//key value pair 

	public static void main(String[] args) {
		TreeMap<String,Integer> marks=new TreeMap<>();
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
