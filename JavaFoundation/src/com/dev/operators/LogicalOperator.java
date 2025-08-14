package com.dev.operators;

public class LogicalOperator {
	
	public static void main(String[] args) {
		
		//&& = and , || = or , ! = not
		//combine both boolean values
		
		
		int a=10;
		int b=20;
		int c=30;
		
		System.out.println((a>b && a>c));
		System.out.println((a>b || a>c));
		System.out.println( !(a>b));
	}

}
