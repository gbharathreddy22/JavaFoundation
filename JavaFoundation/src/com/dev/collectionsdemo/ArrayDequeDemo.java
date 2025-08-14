package com.dev.collectionsdemo;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
	
	//implementation of deque interface
	//Deque = double ended queue (FIFO structure)
	//Deque is extending queue interface
	//it doesnot allow null elements and much faster
	//this are not used under thread -safe environment
	//Higher in performance compared to Linkedlist and stacks ..etc
	

	public static void main(String[] args) {
		
		ArrayDeque<Integer> arrDeque=new ArrayDeque<>();
		arrDeque.add(100);
		arrDeque.add(200);
		arrDeque.add(300);
		arrDeque.add(400);
		arrDeque.add(500);
		
		System.out.println(arrDeque);
		
		arrDeque.remove();  //FIFO
		System.out.println(arrDeque);
		
		arrDeque.addFirst(25);
		System.out.println(arrDeque);
		
		arrDeque.addLast(50);
		System.out.println(arrDeque);

	}

}
