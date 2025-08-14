package com.dev.arrays;

public class TwoDimensionalArrays {

	public static void main(String[] args) {
		//int arr[][]=new int[3][2] 3 rows 2 columns
		int arr[][]=new int[3][2];
		
		arr[0][0] = 100;
		arr[1][0] = 200;
		arr[2][0] = 300;
		
		arr[0][1] = 400;
		arr[1][1] = 500;
		arr[2][1] = 600;
		
		System.out.println(arr.length); //no.of rows
		System.out.println(arr[0].length); //no.of columns
		
		for (int i=0;i<arr.length;i++) {
			for (int j=0;j<arr[i].length;j++) {
				System.out.println(arr[i][j]);
			}
		}
		
		System.out.println("**********");
		
		String str[][] = new String[3][2];
		
		str[0][0] = "Book";
		str[0][1] = "Java Programming";
		
		str[1][0] = "Telivison";
		str[1][1] = "Samsung";
		
		str[2][0] = "Mobile";
		str[2][1] = "Realme";
		
		for (int i=0;i<arr.length;i++) {
			for (int j=0;j<arr[i].length;j++) {
				System.out.println(str[i][j]);
			}
		}
		
		//Associative type array
		//object is the super class in java
		
		System.out.println("**********");
		
		Object objArr[][]= new Object[5][1];
		
		objArr[0][0] = "Bharath";
		objArr[1][0] = 111;
		objArr[2][0] = 'M';
		objArr[3][0] = 345.67;
		objArr[4][0] = true;
		
		for (int i=0;i<objArr.length;i++) {
			for (int j=0;j<objArr[i].length;j++) {
				System.out.println(objArr[i][j]);
			}
		}
		
	}

}
