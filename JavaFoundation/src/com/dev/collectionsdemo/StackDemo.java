package com.dev.collectionsdemo;

import java.util.Stack;

public class StackDemo {
	
	//extends the vector clss: inherits the synchronized methods: this makes it a thread safe
	//low performance
	//linear data structure - LIFO last in first out
	public static void main(String[] args) {
		
		Stack<Integer> stk =new Stack<>();
		stk.add(10);
		stk.add(30);
		stk.add(50);
		stk.add(100);
		
		System.out.println(stk);
		
		stk.push(25);
		System.out.println(stk);
		
		System.out.println(stk.peek());
		
		stk.pop();
		System.out.println(stk);
		
		System.out.println(stk.isEmpty());
		
		int search=stk.search(20);
		System.out.println(search);
		
		stk.clear();
		System.out.println(stk);
		

	}

}
