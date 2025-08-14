package com.dev.collectionsdemo;

import java.util.Arrays;

public class ArraysDemo {
	
	public static void main(String[] args) {
		int[] array2= {1,2,90,5,8,9,50,52};
		Arrays.sort(array2);  //sorting
		for(int i : array2) {
			System.out.println(i); //printed post sorting
		}
		int[] array3= {1,2,90,5,8,9,50,52};
		int[] array1={1,2,90,5,8,9,50,52};
		
		System.out.println(Arrays.equals(array1,array3));
		
		
		int[] copyArray=Arrays.copyOf(array1, array1.length);
		for(int i : copyArray) {
			System.out.println(i); 
		}
	}

}
