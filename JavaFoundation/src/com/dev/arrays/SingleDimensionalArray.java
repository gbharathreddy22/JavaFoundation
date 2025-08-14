package com.dev.arrays;

import java.util.Arrays;

public class SingleDimensionalArray {
	
	public static void main(String[] args) {
		
		//DataType VariableName[] = new DataType[size of array];
		
		// different types of creating an array
		int arr[] = new int[4];
		
		//int i[] = {100,200,300,400,500}; // size = 5 
		
		//int []i1 = {10,20};
		
		//int[] i2= {}; 
		
		arr[0] = 100;
		arr[1] = 200;
		arr[2] = 300;
		arr[3] = 400;
		
		System.out.println(arr.length); // size of the array
		//normal for loop
		for (int i=0;i < arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		//advanced for loop
		for(int i : arr) {
			System.out.println(i);
		}
		
		String str[]= {"Bharath","Smith","Allan","Jones","Stancy"};
		System.out.println("Length of the string array is :" + str.length );
		//advanced for loop
		for(String s : str) {
			System.out.println(s);
		}
		System.out.println("******************");
		Arrays.sort(str);
		for(String s : str) {
			System.out.println(s);
		}
	}

}
