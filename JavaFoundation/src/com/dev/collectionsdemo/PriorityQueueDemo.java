package com.dev.collectionsdemo;

import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {
		
		PriorityQueue<Integer> pqu=new PriorityQueue<>();
		
		pqu.add(100);
		pqu.add(200);
		pqu.add(300);
		System.out.println(pqu);
		
		pqu.offer(1000);
		System.out.println(pqu);
		
		pqu.remove();
		System.out.println(pqu);
		//here priority queue maintains min heap by default . so if any element is removed it reorders then again
		
		System.out.println(pqu.poll());
		//remove jst removes the element ..poll removes and returns the element
	}

}
