package com.dev.operators;

public class UnaryOperators {
	
	public static void main(String[] args) {
		
		// (-) , !, ++ , --
		
		int a=10;
		a=a++;
		System.out.println(a);
		
		a = ++a;
		System.out.println(a);
		
		int b=2;
		b=b--;
		System.out.println(b);
		b=--b;
		System.out.println(b);
		
		int x=7;
		int res1 = x++-x++-x--;
		System.out.println(res1);
		System.out.println(x);
		
	}

}
